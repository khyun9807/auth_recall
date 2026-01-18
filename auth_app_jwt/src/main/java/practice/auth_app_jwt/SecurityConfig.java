package practice.auth_app_jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import practice.auth_app_jwt.jwt.JwtAuthenticationProvider;
import practice.auth_app_jwt.jwt.JwtLoginFilter;
import practice.auth_app_jwt.jwt.JwtValidateFilter;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
public class SecurityConfig extends UsernamePasswordAuthenticationFilter {

    private final JwtAuthenticationProvider jwtAuthenticationProvider;

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(jwtAuthenticationProvider);
    }



    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
        httpSecurity.csrf(AbstractHttpConfigurer::disable);
        httpSecurity.formLogin(AbstractHttpConfigurer::disable);
        httpSecurity.httpBasic(AbstractHttpConfigurer::disable);
        httpSecurity.sessionManagement(
                session->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
        );

        httpSecurity.authorizeHttpRequests(
                auth->auth
                        .requestMatchers(
                                "/",
                                "/login",
                                "/join"
                        ).permitAll()
                        .requestMatchers(
                                "/page"
                        ).authenticated()
                        .requestMatchers(
                                "/admin-page"
                        ).hasRole("ADMIN")
                        .anyRequest().denyAll()
        );


        httpSecurity.addFilterBefore(
                new JwtValidateFilter(),
                JwtLoginFilter.class
        );

        httpSecurity.addFilterAt(
                new JwtLoginFilter(),
                UsernamePasswordAuthenticationFilter.class
        );

        return httpSecurity.build();
    }

}
