package com.example.nyftauthservice.models;


import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends  BaseModel{

    @OneToOne(mappedBy = "booking")
    private Review review;

    @ManyToOne
    @JoinColumn( name = "driver_id")
    private Driver driver;

    @ManyToOne
    @JoinColumn(name = "passanger_id",nullable = false)
    private  Passanger passanger;

    @Enumerated( value = EnumType.STRING)
    private  BookingStatus bookingStatus;



    @Temporal(value= TemporalType.TIMESTAMP)
    private Date startTime;

    private  Date endTime;

    private  Long totalDistance;


}
