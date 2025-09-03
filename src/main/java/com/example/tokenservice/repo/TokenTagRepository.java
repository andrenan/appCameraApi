package com.example.tokenservice.repo;

import com.example.tokenservice.entity.TokenTag;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface TokenTagRepository extends JpaRepository<TokenTag, UUID> {
    boolean existsByToken(String token);
    Optional<TokenTag> findByToken(String token);
}