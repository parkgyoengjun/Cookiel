package com.example.Cookie.sercice;

import com.example.Cookie.domain.dto.JoinRequest;
import com.example.Cookie.domain.dto.LoginRequest;
import com.example.Cookie.domain.entity.User;
import com.example.Cookie.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    /**
     * loginId 중복체크
     * 회원가입 기능 구현 시 사용
     * 중복되면 true return
     */
    public boolean checkLoginIdDuplicate(String loginId) {
        return repository.existsByLoginId(loginId);
    }

    /**
     * nickname 중복체크
     * 회원가입 기능 구현 시 사용
     * 중복되면 true return
     */
    public boolean checkNicknameDuplicate(String nickname) {
        return repository.existsByNickname(nickname);
    }

    /**
     * 회원가입 기능 1
     * 화면에서 JoinRequest(loginId, password, nickname) 을 입력받아 User로 변환 후 저장
     * loginId, nickname 중복 체크는 Controller에서 진행 => 에러 메세지 출력을 위해
     */
    public void join(JoinRequest req) {
        repository.save(req.toEntity());
    }

    /**
     * 로그인 기능
     * 회면에서 LoginRequest(loginId, password)을 입력받아 loginId 와 password가 일치하면 User return
     * loginId가 존재하지 않거나 password 가 일치하지 않으면 null return
     */
    public User login(LoginRequest req) {
        Optional<User> byLoginId = repository.findByLoginId(req.getLoginId());

        // loginId 와 일치하는 User 가 없으면 null return
        if (byLoginId.isEmpty()) {
            return null;
        }

        User user = byLoginId.get();

        // 찾아온 User 의 password와 입력된 password 가 다르면 null return
        if (!user.getPassword().equals(req.getPassword())) {
            return null;
        }
        return user;
    }

    /**
     * userId(Long) 를 입력받아 User 을 return 해주는 기능
     * 인증, 인가 시 사용
     * userId 가 null 이거나 (로그인x) userId 로 찾아온 User 가 없으면 null return
     * userId 로 찾아온 User 가 존재하면 User return
     */
    public User getLoginUserById(Long userId) {
        if(userId == null) return null;

        Optional<User> byId = repository.findById(userId);
        if(byId.isEmpty()) return null;

        return byId.get();
    }

    /**
     * loginId(String) 를 입력받아 User 을 return 해주는 기능
     * 인증, 인가 시 사용
     * loginId 가 null 이거나(로그인x) userId 로 찾아온 User 가 없으면 null return
     * loginId 로 찾아온 User 가 존재하면 User return
     */
    public User getLoginUserByLoginId(String loginId) {
        if(loginId == null) return null;

        Optional<User> byLoginId = repository.findByLoginId(loginId);
        if(byLoginId.isEmpty()) return null;

        return byLoginId.get();
    }
}///
