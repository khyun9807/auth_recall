package com.auth_recall;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface UserRepository extends JpaRepository<UserEntity,Long> {
    Boolean existsByUsername(String username);

    UserEntity findByUsername(String username);
}
