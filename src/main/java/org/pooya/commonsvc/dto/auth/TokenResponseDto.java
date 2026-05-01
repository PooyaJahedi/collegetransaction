package org.pooya.commonsvc.dto.auth;

public class TokenResponseDto {
    private String token;

    public String getToken() {
        return this.token;
    }

    public void setToken(final String token) {
        this.token = token;
    }

    public TokenResponseDto(final String token) {
        this.token = token;
    }
}
