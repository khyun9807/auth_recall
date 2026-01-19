package practice.auth_app_jwt.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import practice.auth_app_jwt.dto.JoinRequestDTO;
import practice.auth_app_jwt.dto.LoginResponseDTO;
import practice.auth_app_jwt.service.JoinService;
import practice.auth_app_jwt.common.KakaoInfo;
import practice.auth_app_jwt.service.KakaoOAuthService;
import practice.auth_app_jwt.service.LoginService;

@RestController
@RequiredArgsConstructor
public class JoinController {

    private final JoinService joinService;
    private final KakaoOAuthService kakaoOAuthService;
    private final LoginService loginService;

    @PostMapping("/join")
    public ResponseEntity<LoginResponseDTO> join(
            @RequestBody JoinRequestDTO joinRequestDTO,
            HttpServletResponse response
    ){
        KakaoInfo kakaoInfo = kakaoOAuthService.getKakaoInfo(joinRequestDTO.getOAuthToken());

        joinService.join(kakaoInfo);
        LoginResponseDTO loginResponseDTO = loginService.loginWithKakao(kakaoInfo, response);

        return ResponseEntity.ok(
                loginResponseDTO
        );
    }
}
