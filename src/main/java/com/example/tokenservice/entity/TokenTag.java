package com.example.tokenservice.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "token_tag", uniqueConstraints = {
        @UniqueConstraint(name = "ux_token_tag_token", columnNames = {"token"})
})
public class TokenTag {
    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, length = 64)
    private String token;

    @Column(name = "created_at_utc", nullable = false, columnDefinition = "TIMESTAMPTZ")
    private OffsetDateTime createdAtUtc;

    @Column(name = "created_by", length = 120)
    private String createdBy;

    @Column(name = "requester_ip")
    private String requesterIp;

    @Column(name = "user_agent")
    private String userAgent;

    protected TokenTag() {}
    public TokenTag(UUID id, String token, OffsetDateTime createdAtUtc, String createdBy, String requesterIp, String userAgent) {
        this.id = id;
        this.token = token;
        this.createdAtUtc = createdAtUtc;
        this.createdBy = createdBy;
        this.requesterIp = requesterIp;
        this.userAgent = userAgent;
    }
    public UUID getId() { return id; }
    public String getToken() { return token; }
    public OffsetDateTime getCreatedAtUtc() { return createdAtUtc; }
}