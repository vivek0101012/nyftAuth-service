package com.example.nyftauthservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PassangerSignupRequestDto {

   private String email;

   private  String password;

   private  String phoneNumber;

   private  String name;


}