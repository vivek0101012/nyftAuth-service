package com.example.nyftauthservice.services;


import com.example.nyftauthservice.dto.PassangerDto;
import com.example.nyftauthservice.dto.PassangerSignupRequestDto;
import com.example.nyftauthservice.models.Passanger;
import com.example.nyftauthservice.repositories.PassangerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {


    private final PassangerRepository passangerRepository;
    private  final PasswordEncoder passwordEncoder;
    private  final  JwtService jwtService;

    public AuthService(PassangerRepository passangerRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.passangerRepository = passangerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String signUpPassanger(PassangerSignupRequestDto request){
        Passanger passanger= Passanger.builder()
                .email(request.getEmail())
                .name(request.getName())
                .phoneNumber(request.getPhoneNumber())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        passangerRepository.save(passanger);
        String  token=  jwtService.createToken(passanger);
        System.out.println(token);
        token = token.replaceFirst("a", "b");


        System.out.println( jwtService.parseClaims(token)); ;

        return  token;



    }

}
