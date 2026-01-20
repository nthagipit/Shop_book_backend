package com.gipit.bookshop_backend.dto.User;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {
    private String lastName;
    private String firstName;
    private String phone;
    private String email;
    private String gender;
    private String provider;
}
