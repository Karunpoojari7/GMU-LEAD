package com.gmu.auth.token.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gmu.auth.token.entity.RefreshToken;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);
    
    @Query("""
    	       SELECT rt
    	       FROM RefreshToken rt
    	       JOIN FETCH rt.user
    	       WHERE rt.token = :token
    	       """)
    	Optional<RefreshToken> findByTokenWithUser(
    	        String token);

    void deleteByUserId(Long userId);
    

    List<RefreshToken> findByUserId(Long userId);
}