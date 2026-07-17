package by.manager.url.urlmanager.auth.service.impl;

import by.manager.url.urlmanager.auth.dto.AuthRequestDTO;
import by.manager.url.urlmanager.auth.service.AuthService;
import by.manager.url.urlmanager.exception.ResourceAlreadyExistsException;
import by.manager.url.urlmanager.exception.UnauthorizedException;
import by.manager.url.urlmanager.security.JwtCore;
import by.manager.url.urlmanager.user.model.User;
import by.manager.url.urlmanager.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtCore jwtCore;

    public String registerUser(AuthRequestDTO authRequestDTO) {
        if (userRepository.existsByEmail(authRequestDTO.getEmail())) {
            throw new ResourceAlreadyExistsException("User with email already exists!");
        }

        User user = User.builder()
                .email(authRequestDTO.getEmail())
                .login(authRequestDTO.getLogin())
                .hashPassword(passwordEncoder.encode(authRequestDTO.getPassword()))
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return jwtCore.generateToken(user.getLogin());
    }

    public String loginUser(AuthRequestDTO authDTO) {
        User user = userRepository.findByEmail(authDTO.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Email or password incorrect!"));

        if (!passwordEncoder.matches(authDTO.getPassword(), user.getHashPassword())) {
            throw new UnauthorizedException("Email or password incorrect");
        }

        return jwtCore.generateToken(user.getLogin());
    }

}
