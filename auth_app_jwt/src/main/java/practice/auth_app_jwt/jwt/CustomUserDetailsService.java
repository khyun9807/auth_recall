package practice.auth_app_jwt.jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import practice.auth_app_jwt.service.UserEntityService;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserEntityService userEntityService;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        return userEntityService.getWithUserId(Long.valueOf(username))
                .map(CustomUserDetails::new)
                .orElseThrow(
                        () -> new UsernameNotFoundException(username)
                );
    }
}
