package com.example.nyftauthservice.services;

import com.example.nyftauthservice.models.Booking;
import com.example.nyftauthservice.models.Passanger;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.hibernate.engine.spi.ActionQueue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

import static io.jsonwebtoken.Jwts.builder;

@Service
public class JwtService {

    @Value("${jwt.expiry}")
    private  int jwtexpiry;

    @Value("${jwt.secret}")
    private  String secret;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }


    //creates token based on some pay load
    public   String createToken(Passanger payload){


        Instant now = Instant.now();
        Instant expiry=
                Instant.now().plus(Duration.ofSeconds(jwtexpiry));
        return Jwts.builder()
                .subject(payload.getEmail())
                .claim( "name",payload.getName())
                .claim(  "phoneNumber",payload.getPhoneNumber())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(getSigningKey())
                .compact();
    }



    public Claims parseClaims(String token) {
        return  Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


    public String  extractUserName(String token){
        return  parseClaims(token).getSubject();

    }

    public Date  extractExpiration(String token){
        return  parseClaims(token).getExpiration();
    }

    public Boolean isTokenExpired(String token){

        return extractExpiration(token)
                .before(new Date());}
    // comparator to compare current date and expiry date

    public  Boolean isTokenValid(String  token,Passanger passanger){

        String username=extractUserName(token);
        return  username.equals(passanger.getEmail()) && !isTokenExpired(token);

    }

}
