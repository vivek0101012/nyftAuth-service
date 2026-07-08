package com.example.nyftauthservice.security;

import com.example.nyftauthservice.models.Passanger;
import com.example.nyftauthservice.repositories.PassangerRepository;
import com.example.nyftauthservice.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthFilter extends OncePerRequestFilter {


    private  final JwtService jwtService;
    private final PassangerRepository passengerRepository;


    public JwtAuthFilter(JwtService jwtService, PassangerRepository passengerRepository) {
        this.jwtService = jwtService;
        this.passengerRepository = passengerRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {



        String authHeader = request.getHeader("Authorization");

        if (authHeader ==null){

            filterChain.doFilter(request,response);
            return;
        }

        String jwt=authHeader.substring(7);

        try {
             String username= jwtService.extractUserName(jwt);

             if (username!=null){
                 Passanger passanger=passengerRepository.findByEmail(username);

                 if (jwtService.isTokenValid(jwt,passanger)){
                     request.setAttribute("authenticatedUser", passanger);

                 }
             }


        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);







    }
}
