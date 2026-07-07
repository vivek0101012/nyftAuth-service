package com.example.nyftauthservice.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(
        name = "bookingReview"
)
@Inheritance(strategy = InheritanceType.JOINED)
public class Review extends  BaseModel {




    @Column(nullable = false)
    private String content;

    private Double stars;



    @OneToOne( cascade = {CascadeType.ALL} ,fetch =FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Booking booking;




}

