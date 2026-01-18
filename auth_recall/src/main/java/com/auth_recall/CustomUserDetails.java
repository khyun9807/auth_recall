package com.auth_recall;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;

@RequiredArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final UserEntity userEntity;

    @Override
    public Collection<? extends GrantedAuthority>
    getAuthorities() {
        Collection<GrantedAuthority> collection=
                new ArrayList<>();

        collection.add(
                new GrantedAuthority() {
                    @Override
                    public @Nullable String getAuthority() {
                        return userEntity.getRole();
                    }
                }
        );

        return collection;
    }

    @Override
    public @Nullable String getPassword() {
        return userEntity.getPassword();
    }

    @Override
    public String getUsername() {
        return userEntity.getUsername();
    }
}
