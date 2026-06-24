/**
 * 認証サービス
 * ユーザ名・パスワードを検証し、JWT Tokenを生成
 */
package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.util.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final String VALID_USER = "chenyun";
    private static final String VALID_PASS = "12345678";

    private final JwtUtil jwtUtil;

    public AuthService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * ログイン
     */
        public LoginResponse login(LoginRequest request) {
        if (VALID_USER.equals(request.getUsername()) && VALID_PASS.equals(request.getPassword())) {
            String token = jwtUtil.generateToken(request.getUsername());
            return new LoginResponse(token, request.getUsername(), "登录成功");
        }
        throw new RuntimeException("用户名或密码错误");
    }
}
