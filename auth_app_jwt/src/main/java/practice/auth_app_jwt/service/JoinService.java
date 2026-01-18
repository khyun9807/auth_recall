package practice.auth_app_jwt.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import practice.auth_app_jwt.common.KakaoInfo;


@Service
@RequiredArgsConstructor
public class JoinService {

    private final UserEntityService userEntityService;

    public void join(KakaoInfo kakaoInfo){

        if(!isAlreadyJoined(kakaoInfo)){
            userEntityService.saveWithKakao(kakaoInfo);
        }
        else {
            throw new RuntimeException("Kakao already joined");
        }
    }

    private boolean isAlreadyJoined(KakaoInfo kakaoInfo){
        return userEntityService.isExists(kakaoInfo);
    }
}
