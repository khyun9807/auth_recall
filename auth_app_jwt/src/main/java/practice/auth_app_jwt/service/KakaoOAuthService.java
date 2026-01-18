package practice.auth_app_jwt.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import practice.auth_app_jwt.common.KakaoInfo;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;

@Service
@RequiredArgsConstructor
public class KakaoOAuthService {
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public KakaoInfo getKakaoInfo(String OAuthToken) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth(OAuthToken);
        httpHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        HttpEntity<Void> httpEntity = new HttpEntity<>(httpHeaders);

        URI uri = UriComponentsBuilder
                .fromUriString("https://kapi.kakao.com")
                .path("/v2/user/me")
                .queryParam(
                        "property_keys",
                        "[\"kakao_account.profile\"]"
                )
                .build()
                .toUri();

        try {
            ResponseEntity<String> responseEntity =
                    restTemplate.exchange(
                            uri, HttpMethod.GET,
                            httpEntity, String.class
                    );

            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                JsonNode responseJson = objectMapper.readTree(
                        responseEntity.getBody()
                );

                String name = responseJson
                        .path("kakao_account")
                        .path("profile")
                        .path("nickname")
                        .asString();

                String kakaoId=responseJson
                        .path("id")
                        .asString();

                return new KakaoInfo(name, kakaoId);
            } else {
                throw new RuntimeException("Kakao account profile not found");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
