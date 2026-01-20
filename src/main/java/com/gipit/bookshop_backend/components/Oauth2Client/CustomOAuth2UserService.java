//
//package com.gipit.bookshop_backend.components.Oauth2Client;
//
//import com.gipit.bookshop_backend.models.CustomUserDetails;
//import com.gipit.bookshop_backend.models.Person;
//import com.gipit.bookshop_backend.models.Role;
//import com.gipit.bookshop_backend.models.User;
//import com.gipit.bookshop_backend.services.impl.RoleService;
//import com.gipit.bookshop_backend.services.impl.UserService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
//import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
//import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
//import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
//import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
//import org.springframework.security.oauth2.core.oidc.user.OidcUser;
//import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient; // Sử dụng WebClient
//
//import java.util.Collections;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class CustomOAuth2UserService implements OAuth2UserService<OidcUserRequest, OidcUser> {
//
//    // Khởi tạo WebClient để tái sử dụng
//    private final WebClient webClient = WebClient.create("https://people.googleapis.com");
//
//    @Override
//    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
//        // Vẫn gọi service mặc định để xử lý cơ chế OAuth2
//        DefaultOidcUserService  defaultService = new DefaultOAuth2UserService();
//        OAuth2User defaultOAuth2User = defaultService.loadUser(userRequest);
//
//        Map<String, Object> attributes = new HashMap<>(defaultOAuth2User.getAttributes());
//
//        String accessToken = userRequest.getAccessToken().getTokenValue();
//
//        // 1. Gọi Google People API và map sang POJO
//        Person person;
//        try {
//            person = webClient.get()
//                    .uri("/v1/people/me", uriBuilder -> uriBuilder
//                            // Đặt các trường cần lấy vào personFields
//                            .queryParam("personFields", "names,emailAddresses,phoneNumbers,genders")
//                            .build())
//                    .header("Authorization", "Bearer " + accessToken)
//                    .retrieve()
//                    // Xử lý lỗi HTTP: Nếu không phải 2xx, ném ra exception
//                    .onStatus(status -> status.isError(), response -> {
//                        log.error("Google People API returned error status: {}", response.statusCode());
//                        return response.bodyToMono(String.class)
//                                .map(body -> new RuntimeException("Google API Error: " + body));
//                    })
//                    .bodyToMono(Person.class) // Tự động map JSON sang object Person
//                    .block(); // Chờ kết quả (trong ngữ cảnh này là chấp nhận được)
//
//        } catch (Exception e) {
//            log.error("Error calling Google People API: {}", e.getMessage());
//            // Có thể ném ra OAuth2AuthenticationException nếu lỗi nghiêm trọng
//            throw new OAuth2AuthenticationException( "Failed to fetch extended user attributes from Google.");
//        }
//
//
//        String email = person != null ? person.getPrimaryEmail() : null;
//        String phone = person != null ? person.getPrimaryPhone() : null;
//        String gender = person != null ? person.getPrimaryGender() : null;
//
//
//        if (email == null || !email.contains("@")) {
//            throw new OAuth2AuthenticationException("Không lấy được email hợp lệ từ Google OAuth2 response");
//        }
//        return new CustomOidcUser(
//                defaultOAuth2User.getAuthorities(),
//                attributes,
//                "email" ,
//                phone,
//                gender
//        );
//    }
//
//
package com.gipit.bookshop_backend.components.Oauth2Client;

import com.gipit.bookshop_backend.models.Person;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;

import org.springframework.security.oauth2.core.OAuth2AuthenticationException;

import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final WebClient webClient = WebClient.create("https://people.googleapis.com");

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

        DefaultOAuth2UserService defaultService = new DefaultOAuth2UserService();
        OAuth2User defaultOAuth2User = defaultService.loadUser(userRequest);

        Map<String, Object> attributes = new HashMap<>(defaultOAuth2User.getAttributes());
        String accessToken = userRequest.getAccessToken().getTokenValue();

        Person person = null;
        String phone = null;
        String gender = null;
        String email = (String) attributes.get("email");

        try {
            person = webClient.get()
                    .uri("/v1/people/me", uriBuilder -> uriBuilder
                            .queryParam("personFields", "names,emailAddresses,phoneNumbers,genders")
                            .build())
                    .header("Authorization", "Bearer " + accessToken)
                    .retrieve()
                    .onStatus(status -> status.isError(), response -> {
                        log.error("Google People API FAILED! Status: {}. Token/Scopes may be invalid.", response.statusCode());
                        return response.bodyToMono(String.class).map(RuntimeException::new);
                    })
                    .bodyToMono(Person.class)
                    .block();

        } catch (Exception e) {
            log.warn("PEOPLE API EXECUTION ERROR. Using default attributes only. Message: {}", e.getMessage());
        }

        if (person != null) {
            phone = person.getPrimaryPhone();
            gender = person.getPrimaryGender();
        }
        if (email == null || !email.contains("@")) {
            throw new OAuth2AuthenticationException("Không lấy được email hợp lệ.");
        }
        attributes.put("phone", phone);
        attributes.put("gender", gender);

        return new DefaultOAuth2User(
                defaultOAuth2User.getAuthorities(),
                attributes,
                "email"
        );
    }
}

