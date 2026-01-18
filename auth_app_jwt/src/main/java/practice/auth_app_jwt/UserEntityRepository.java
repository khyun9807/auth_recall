package practice.auth_app_jwt;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserEntityRepository extends JpaRepository<UserEntity, Long> {
    Boolean existsByNameAndKakaoId(String name, String kakaoId);

    Optional<UserEntity> getUserEntityByNameAndKakaoId(String name, String kakaoId);
}
