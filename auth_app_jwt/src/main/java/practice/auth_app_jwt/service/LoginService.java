package practice.auth_app_jwt.service;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import practice.auth_app_jwt.UserEntity;
import practice.auth_app_jwt.jwt.JWTUtils;
import practice.auth_app_jwt.common.KakaoInfo;
import practice.auth_app_jwt.dto.LoginResponseDTO;

@Service
@RequiredArgsConstructor
public class LoginService {
    private final UserEntityService userEntityService;
    private final JWTUtils jwtUtils;

    public LoginResponseDTO loginWithKakao(
            KakaoInfo kakaoInfo,
            HttpServletResponse response
    ){
        UserEntity kakaoUserEntity =
                userEntityService.getWithKakao(kakaoInfo);

        String accessToken =
                jwtUtils.makeAccessToken(kakaoUserEntity.getId());
        String refreshToken =
                jwtUtils.makeRefreshToken(kakaoUserEntity.getId());

        jwtUtils.storeRefreshTokenInCookie(refreshToken, response);

        return new LoginResponseDTO(accessToken);
    }


}
