package com.example.tokenservice.controller;

import com.example.tokenservice.dto.IssueTokenRequest;
import com.example.tokenservice.dto.TokenResponse;
import com.example.tokenservice.service.TokenIssuerService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tokens")
public class TokenController {
    private final TokenIssuerService service;
    public TokenController(TokenIssuerService service) { this.service = service; }

    @PostMapping("/issue")
    public ResponseEntity<TokenResponse> issue(@Valid @RequestBody(required = false) IssueTokenRequest body,
                                               HttpServletRequest req) {
        String createdBy = (body != null) ? body.createdBy() : null;
        Integer length = (body != null) ? body.length() : null;
        String ip = req.getRemoteAddr();
        String ua = req.getHeader("User-Agent");
        TokenResponse resp = service.issueToken(createdBy, ip, ua, length);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{token}")
    public ResponseEntity<?> exists(@PathVariable String token) {
        return ResponseEntity.ok(service.exists(token));
    }
}