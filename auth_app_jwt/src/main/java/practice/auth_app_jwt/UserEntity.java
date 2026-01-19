package practice.auth_app_jwt;

import jakarta.persistence.*;
import lombok.*;
import practice.auth_app_jwt.common.OAuth2Provider;
import practice.auth_app_jwt.common.UserRole;

import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class UserEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(
            name = "user_entity_id"
    )
    private Long id;

    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    private String name;

    private String kakaoId;

    @Enumerated(EnumType.STRING)
    private OAuth2Provider provider;

    public static UserEntity createKakaoUserEntity(
            UserRole userRole,
            String name, String kakaoId,
            OAuth2Provider provider
    ){
        return UserEntity.builder()
                .userRole(userRole)
                .name(name)
                .kakaoId(kakaoId)
                .provider(provider)
                .build();
    }

    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setKakaoId(String kakaoId) {
        this.kakaoId = kakaoId;
    }

    public void setProvider(OAuth2Provider provider) {
        this.provider = provider;
    }
}
