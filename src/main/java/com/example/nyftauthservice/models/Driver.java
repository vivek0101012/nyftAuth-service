package com.example.nyftauthservice.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Driver extends BaseModel{

    private  String name;
    private String phoneNumber;
    private  String address;

    @Column(nullable = false, unique = true)
    private  String licenseNumber;


    //1:n driver has many bookings
    @OneToMany(mappedBy = "driver",
               cascade = CascadeType.PERSIST,
              fetch = FetchType.LAZY

    )
    @Fetch(FetchMode.SUBSELECT )
    private List<Booking> bookings= new ArrayList<>();

}
