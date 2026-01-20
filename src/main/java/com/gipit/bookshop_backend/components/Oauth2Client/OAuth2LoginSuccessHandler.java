package com.gipit.bookshop_backend.components.Oauth2Client;

import com.gipit.bookshop_backend.components.JwtTokenUtil;
import com.gipit.bookshop_backend.dto.response.AuthenticationResponse;
import com.gipit.bookshop_backend.models.CustomOidcUser;
import com.gipit.bookshop_backend.models.Role;
import com.gipit.bookshop_backend.models.Token;
import com.gipit.bookshop_backend.models.User;
import com.gipit.bookshop_backend.services.impl.RoleService;
import com.gipit.bookshop_backend.services.impl.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {
    private final UserService userService;
    private final RoleService roleService;
    private final JwtTokenUtil jwtTokenUtil;

    @Value("${fontend.url:http://localhost:3000}")
    private String fontendUrl;
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
         DefaultOAuth2User oauthUser = (DefaultOAuth2User) authentication.getPrincipal();
        Map<String,Object> attributes= oauthUser.getAttributes();
        String provider = ((OAuth2AuthenticationToken) authentication).getAuthorizedClientRegistrationId().toUpperCase();


        String name = (String) attributes.get("name");
        String phone = (String) attributes.get("phone");
        String gender = (String) attributes.get("gender");
        String email=null;
        Object emails=  attributes.get("email");
        if(emails instanceof List<?>){
            List<?> emailList= (List<?>) emails;
            if(!emailList.isEmpty() && emailList.get(0) instanceof Map<?,?>){
                Map<?,?> emailMap= (Map<?,?>) emailList.get(0);
                email= (String) emailMap.get("value");
            }
        }else if(emails instanceof String){
            email= (String) emails;
        }
        Role role = roleService.findRoleById(3);
        String finalEmail = email;
        User user = userService.findByEmail(email).orElseGet(() -> {
            User newUser = new User();
            newUser.setEmail(finalEmail);
            newUser.setUsername(generateUsernameFromEmail(finalEmail));
            newUser.setFirstName(name);
            newUser.setPhone(phone);
            newUser.setGender(gender);
            newUser.setActive(true);
            newUser.setProvider(provider);
            newUser.setListRoles(List.of(role));
            User savedUser= userService.saveUser(newUser);
            if (savedUser == null) {
                log.error("FATAL: User ID is NULL after save. Transaction failed.");

            }
            return savedUser;
        });


        String token=jwtTokenUtil.generateToken(user.getUsername(), Token.TokenType.ACCESS);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        AuthenticationResponse auth=AuthenticationResponse.builder()
                .token(token)
                .authenticated(true)
                .build();

        String redirectUrl= UriComponentsBuilder
                .fromUriString(fontendUrl+"/oauth2/callback")
                .queryParam("token",token)
                .queryParam("authenticated",true)
                .build().toUriString();
//        response.getWriter().write(new ObjectMapper().writeValueAsString(auth));
        response.sendRedirect(redirectUrl);
    }
    private String generateUsernameFromEmail(String email) {
        return email.split("@")[0];
    }
}
