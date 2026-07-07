package com.example.nyftauthservice.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Passanger extends  BaseModel{

    private  String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private  String password;

    @Column(nullable = false)
    private  String phoneNumber;

    @Column(nullable = false)
    @OneToMany( mappedBy = "passanger")
    private List<Booking> Booking = new ArrayList<>();

}
