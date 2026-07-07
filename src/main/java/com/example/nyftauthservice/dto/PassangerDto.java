package com.example.nyftauthservice.dto;

import com.example.nyftauthservice.models.Passanger;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PassangerDto {


    private  Long id;
    private String email;

    private  String password;//encrypted password

    private  String phoneNumber;

    private  String name;


    private LocalDateTime createdAt;

    public static PassangerDto converter(Passanger p){
        return PassangerDto.builder()
                .id(p.getId())
                .email(p.getEmail())
                .password(p.getPassword())
                .phoneNumber(p.getPhoneNumber())
                .name(p.getName())
                .createdAt(p.getCreatedAt())
                .build();
    }

}
