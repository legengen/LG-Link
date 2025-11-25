package com.legengen.lglink.api.assembler;

import com.legengen.lglink.api.model.UserAuthentication;
import com.legengen.lglink.api.model.UserRegister;
import com.legengen.lglink.api.model.UserResponse;
import com.legengen.lglink.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserAssembler {
    private final ModelMapper modelMapper;

    public UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

    public User toUser(UserAuthentication authentication) {
        return modelMapper.map(authentication, User.class);
    }

    public  User toUser(UserRegister userRegister) {
        return modelMapper.map(userRegister, User.class);
    }
}
