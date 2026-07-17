package by.manager.url.urlmanager.auth.controller;

import by.manager.url.urlmanager.auth.dto.AuthRequestDTO;
import by.manager.url.urlmanager.auth.service.impl.AuthServiceImpl;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthControllerImpl {
    private final AuthServiceImpl authServiceImpl;

    public AuthControllerImpl(AuthServiceImpl authServiceImpl) {
        this.authServiceImpl = authServiceImpl;
    }

    private void setCookie(HttpServletResponse response, String token) {
        Cookie cookie = new Cookie("jwt-token", token);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(24 * 60 * 60);

        response.addCookie(cookie);
    }

    private void deleteCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie("jwt-token", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0);

        response.addCookie(cookie);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequestDTO request, HttpServletResponse response) {
        String token = authServiceImpl.registerUser(request);

        setCookie(response, token);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequestDTO authDTO, HttpServletResponse response) {
        String token = authServiceImpl.loginUser(authDTO);

        setCookie(response, token);

        return ResponseEntity.ok("Successfully logged in!");
    }

    @PostMapping("logout")
    public ResponseEntity<String> logout(HttpServletResponse response) {
        deleteCookie(response);

        return ResponseEntity.ok("Successfully logged out!");
    }

}
