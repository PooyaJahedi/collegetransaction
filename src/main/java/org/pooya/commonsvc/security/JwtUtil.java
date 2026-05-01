package org.pooya.commonsvc.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.incn.common.configs.model.ClientPrinciple;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private static final long serialVersionUID = -2550185165626007488L;
    public static final long JWT_TOKEN_VALIDITY = 86400000L;
    @Value("${jwt.secret:#{'GlCUaHlZfK0qLMKBNcpAvdOpHrDoT9FKUlK7Ycxc2YQ0Ql1hdufHuXO'}}")
    private String secret;

    public JwtUtil() {
    }

    public String getUsernameFromToken(String token) {
        return (String)this.getClaimFromToken(token, Claims::getSubject);
    }

    public Date getExpirationDateFromToken(String token) {
        return (Date)this.getClaimFromToken(token, Claims::getExpiration);
    }

    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        Claims claims = this.getAllClaimsFromToken(token);
        return (T)claimsResolver.apply(claims);
    }

    private Claims getAllClaimsFromToken(String token) {
        return (Claims)Jwts.parser().setSigningKey(this.secret).parseClaimsJws(token).getBody();
    }

    public Boolean isTokenExpired(String token) {
        Date expiration = this.getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }

    public String doGenerateToken(Map<String, Object> claims, String subject) {
        return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis())).setExpiration(new Date(System.currentTimeMillis() + 86400000L)).signWith(SignatureAlgorithm.HS512, this.secret).compact();
    }

    public Boolean validateToken(String token) {
        return !this.isTokenExpired(token);
    }

    public String generateTokenForUsers(ClientPrinciple principle, String username) {
        Map<String, Object> claims = new HashMap();
        claims.put("username", username);
        claims.put("userId", principle.getUserId());
        claims.put("roles", this.commaSeperated(principle.getRoles()));
        claims.put("iin", principle.getIin());
        claims.put("provider", principle.getProvider());
        claims.put("isPlain", principle.getIsPlain());
        claims.put("channelType", principle.getChannelType());
        String token = this.doGenerateToken(claims, username);
        return token;
    }

    private String commaSeperated(List<String> strings) {
        return String.join(",", strings);
    }
}

