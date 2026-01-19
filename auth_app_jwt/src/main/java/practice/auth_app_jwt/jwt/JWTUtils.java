package practice.auth_app_jwt.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.impl.DefaultJwtParserBuilder;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTUtils implements AuthenticationConverter {
    private final String secretKey = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
    private final long accessTokenTime=60*60*1000L/2;
    private final long refreshTokenTime=60*60*1000L;
    private final SecretKey key = Keys.hmacShaKeyFor((secretKey.getBytes()));

    public String makeAccessToken(long userId){
        return makeToken(String.valueOf(userId),accessTokenTime);
    }

    public String makeRefreshToken(long userId){
        return makeToken(String.valueOf(userId),refreshTokenTime);
    }

    private String makeToken(String userId,long maxAge){

        return Jwts.builder()
                .subject(userId)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+maxAge))
                .signWith(key)
                .compact();
    }

    public void storeRefreshTokenInCookie(
            String refreshToken,
            HttpServletResponse response
    ) {
        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setMaxAge((int)(refreshTokenTime/1000));
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
    }

    public String getUserIdFromToken(String token) {
        return parseClaims(token).getPayload().getSubject();
    }

    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private Jws<Claims> parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);
    }

    @Override
    public JwtAuthenticationToken convert(HttpServletRequest request) {
        String authorizationHeader =
                request.getHeader("Authorization");
        if (
                authorizationHeader == null ||
                        !authorizationHeader.startsWith("Bearer ")
        ) {
            return null;
        }

        String token = authorizationHeader.substring(7);
        if (token.isEmpty()) {
            return null;
        }

        return JwtAuthenticationToken.unauthenticated(token);
    }
}
