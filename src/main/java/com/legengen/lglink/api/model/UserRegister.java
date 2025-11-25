package com.legengen.lglink.api.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRegister {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;
}
