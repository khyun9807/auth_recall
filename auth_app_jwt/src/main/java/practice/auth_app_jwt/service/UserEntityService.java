package practice.auth_app_jwt.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import practice.auth_app_jwt.*;
import practice.auth_app_jwt.common.KakaoInfo;
import practice.auth_app_jwt.common.OAuth2Provider;
import practice.auth_app_jwt.common.UserRole;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserEntityService {
    private final UserEntityRepository userEntityRepository;

    public void saveWithKakao(KakaoInfo kakaoInfo) {
        UserEntity userEntity =
        UserEntity.createKakaoUserEntity(
                UserRole.USER,
                kakaoInfo.getName(),
                kakaoInfo.getKakaoId(),
                OAuth2Provider.KAKAO
        );

        userEntityRepository.save(userEntity);
    }

    public UserEntity getWithKakao(KakaoInfo kakaoInfo) {
        return userEntityRepository.getUserEntityByNameAndKakaoId(
                kakaoInfo.getName(),
                kakaoInfo.getKakaoId()
        ).orElseThrow(
                () -> new RuntimeException("Kakao info not found in db")
        );
    }

    public Optional<UserEntity> getWithUserId(Long userId) {
        return userEntityRepository.findById(userId);
    }

    public boolean isExists(KakaoInfo kakaoInfo) {
        return userEntityRepository.existsByNameAndKakaoId(
                kakaoInfo.getName(),
                kakaoInfo.getKakaoId()
        );
    }



}
