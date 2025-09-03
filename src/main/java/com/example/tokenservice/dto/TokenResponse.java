package com.example.tokenservice.dto;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

public final class TokenResponse {
    private final UUID id;
    private final String token;
    private final OffsetDateTime createdAtUtc;

    public TokenResponse(
            UUID id,
            String token,
            OffsetDateTime createdAtUtc
    ) {
        this.id = id;
        this.token = token;
        this.createdAtUtc = createdAtUtc;
    }

    public UUID id() {
        return id;
    }

    public String token() {
        return token;
    }

    public OffsetDateTime createdAtUtc() {
        return createdAtUtc;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (TokenResponse) obj;
        return Objects.equals(this.id, that.id) &&
                Objects.equals(this.token, that.token) &&
                Objects.equals(this.createdAtUtc, that.createdAtUtc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, token, createdAtUtc);
    }

    @Override
    public String toString() {
        return "TokenResponse[" +
                "id=" + id + ", " +
                "token=" + token + ", " +
                "createdAtUtc=" + createdAtUtc + ']';
    }
}