package com.example.Cookie.domain.dto;

import com.example.Cookie.domain.UserRole;
import com.example.Cookie.domain.entity.User;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class JoinRequest {

    @NotBlank(message = "아이디가 비어있습니다.")
    private String loginId;

    @NotBlank(message = "비밀번호가 비어있습니다.")
    private String password;
    private String passwordCheck;

    @NotBlank(message = "닉네임이 비어있습니다.")
    private String nickname;

    // 비밀번호 암호화x
    public User toEntity() {
        return User.builder()
                .loginId(this.loginId)
                .password(this.password)
                .nickname(this.nickname)
                .role(UserRole.USER)
                .build();
    }

    // 비밀번호 암화화 o
    public User toEntity(String encodePassword) {
        return User.builder()
                .loginId(this.loginId)
                .password(encodePassword)
                .nickname(this.nickname)
                .role(UserRole.USER)
                .build();
    }
}///
