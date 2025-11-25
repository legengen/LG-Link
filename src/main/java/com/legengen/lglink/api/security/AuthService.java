package com.legengen.lglink.api.security;

import com.legengen.lglink.api.assembler.UserAssembler;
import com.legengen.lglink.api.model.UserAuthentication;
import com.legengen.lglink.api.model.UserResponse;
import com.legengen.lglink.domain.Repository.UserRepository;
import com.legengen.lglink.domain.model.User;
import com.legengen.lglink.domain.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final UserAssembler userAssembler;
    private final UserService userService;

    public UserResponse register(User user) {
        return userAssembler.toUserResponse(userService.save(user));
    }

    public UserResponse authenticate(User user) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getEmail(), user.getPassword()));

        var u = userRepository.findByEmail(user.getEmail());

        return userAssembler.toUserResponse(u.get());
    }
}
