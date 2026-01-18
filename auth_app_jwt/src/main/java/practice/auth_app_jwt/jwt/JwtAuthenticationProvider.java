package practice.auth_app_jwt.jwt;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationProvider implements AuthenticationProvider {

    private final JWTUtils jwtUtils;
    private final UserDetailsService userDetailsService;

    @Override
    public @Nullable Authentication authenticate(
            Authentication authentication
    )throws AuthenticationException {
        String accessToken=
                (String) authentication.getCredentials();

        try{
            jwtUtils.validateToken(accessToken);

            String userEntityId=jwtUtils.getUserIdFromToken(accessToken);

            UserDetails userDetails =
                    userDetailsService.loadUserByUsername(userEntityId);

            return JwtAuthenticationToken
                    .authenticated(
                            userDetails,
                            accessToken,
                            userDetails.getAuthorities()
                    );
        }
        catch (AuthenticationException e){
            throw new BadCredentialsException(e.getMessage()+" jwt token is weird");
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return JwtAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
