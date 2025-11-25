package com.legengen.lglink.api.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAuthentication {

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    public UserResponse toUserResponse() {
        return UserResponse.builder()
                .email(email)
                .password(password)
                .build();
    }
}
