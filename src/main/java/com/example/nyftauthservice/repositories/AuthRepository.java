package com.example.nyftauthservice.repositories;

import com.example.nyftauthservice.models.Passanger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends JpaRepository<Passanger,Long> {
}
