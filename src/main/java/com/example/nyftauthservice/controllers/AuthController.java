package com.example.nyftauthservice.controllers;


import com.example.nyftauthservice.dto.PassangerDto;
import com.example.nyftauthservice.dto.PassangerSignupRequestDto;
import com.example.nyftauthservice.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/auth")
@RestController
public class AuthController {
    private  final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup/passanger")
    public ResponseEntity<PassangerDto> signUp (@RequestBody PassangerSignupRequestDto request){

    PassangerDto response= authService.signUpPassanger(request);
    return ResponseEntity.ok(response);
    }


}
