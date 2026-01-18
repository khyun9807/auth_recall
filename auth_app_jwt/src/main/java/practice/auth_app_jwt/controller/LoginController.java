package practice.auth_app_jwt.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import practice.auth_app_jwt.common.KakaoInfo;
import practice.auth_app_jwt.dto.LoginRequestDTO;
import practice.auth_app_jwt.dto.LoginResponseDTO;
import practice.auth_app_jwt.service.KakaoOAuthService;
import practice.auth_app_jwt.service.LoginService;

@RestController
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;
    private final KakaoOAuthService kakaoOAuthService;

    @PostMapping("/loginWithKakao")
    public LoginResponseDTO loginWithKakao(
            @RequestBody
            LoginRequestDTO loginRequestDTO,
            HttpServletResponse response
    ){
        KakaoInfo kakaoInfo =
                kakaoOAuthService.getKakaoInfo(loginRequestDTO.getOAuthToken());

        return loginService.loginWithKakao(kakaoInfo,response);
    }
}
