package ss7.sessionbasic;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        //실무에서는 폼로그인시 이러면 안대, 매번 폼태그 요청시 _csrf토큰을 받아야함
        http.csrf(csrf->csrf.disable());

        http.formLogin(
                login
                        ->
                login
                        .loginProcessingUrl("/login")
                        .loginPage("/login")
        );

        http
                .authorizeHttpRequests(
                        auth
                                ->
                                auth
                                .requestMatchers(
                                        "/",
                                        "/join",
                                        "/login"
                                ).permitAll()
                                .requestMatchers(
                                        "/user",
                                        "/post/**"
                                ).hasRole("USER")
                                .requestMatchers(
                                        "/admin"
                                ).hasRole("ADMIN")
                                .anyRequest().denyAll()
                        );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
