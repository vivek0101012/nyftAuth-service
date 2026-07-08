package com.example.nyftauthservice.repositories;

import com.example.nyftauthservice.models.Passanger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassangerRepository extends JpaRepository<Passanger,Long> {

    Passanger findByEmail(String  email);
}
