package com.example.tokenservice.service;

import com.example.tokenservice.dto.TokenResponse;
import com.example.tokenservice.entity.TokenTag;
import com.example.tokenservice.repo.TokenTagRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.security.SecureRandom;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Service
public class TokenIssuerService {
    private static final String BASE62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final SecureRandom RNG = new SecureRandom();
    private final TokenTagRepository repo;
    public TokenIssuerService(TokenTagRepository repo) { this.repo = repo; }

    @Transactional
    public TokenResponse issueToken(String createdBy, String requesterIp, String userAgent, Integer lengthOpt) {
        final int length = (lengthOpt == null) ? 24 : Math.max(8, Math.min(64, lengthOpt));
        int attempts = 0;
        final int maxAttempts = 5;
        while (true) {
            attempts++;
            String token = randomBase62(length);
            try {
                TokenTag saved = repo.save(new TokenTag(
                        UUID.randomUUID(),
                        token,
                        OffsetDateTime.now(ZoneOffset.UTC),
                        createdBy,
                        requesterIp,
                        userAgent
                ));
                return new TokenResponse(saved.getId(), saved.getToken(), saved.getCreatedAtUtc());
            } catch (DataIntegrityViolationException ex) {
                if (attempts >= maxAttempts) {
                    throw new RuntimeException("No se pudo generar token único tras " + maxAttempts + " intentos", ex);
                }
            }
        }
    }
    public boolean exists(String token) { return repo.existsByToken(token); }
    private static String randomBase62(int len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(BASE62.charAt(RNG.nextInt(BASE62.length())));
        }
        return sb.toString();
    }
}