package com.legengen.lglink.api.security;

import com.legengen.lglink.api.assembler.UserAssembler;
import com.legengen.lglink.api.model.UserAuthentication;
import com.legengen.lglink.api.model.UserRegister;
import com.legengen.lglink.api.model.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserAssembler userAssembler;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRegister userRegister) {
        var user = userAssembler.toUser(userRegister);
        return ResponseEntity.ok(authService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> authenticate(@Valid @RequestBody UserAuthentication userAuthentication) {
        var user = userAssembler.toUser(userAuthentication);
        return ResponseEntity.ok(authService.authenticate(user));
    }

}
