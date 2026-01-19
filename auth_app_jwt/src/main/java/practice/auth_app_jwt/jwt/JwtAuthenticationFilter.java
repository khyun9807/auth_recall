package practice.auth_app_jwt.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JWTUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        //인증 안된 authentication 만들기
        Authentication auth = jwtUtils.convert(request);
        if (auth == null) {
            filterChain.doFilter(request, response);
            return;
        }


        Authentication authResult = authenticationManager.authenticate(auth);
        if (authResult == null) {
            filterChain.doFilter(request, response);
            return;
        }

        SecurityContextHolder.getContext()
                .setAuthentication(authResult);

        filterChain.doFilter(request, response);
    }
}
