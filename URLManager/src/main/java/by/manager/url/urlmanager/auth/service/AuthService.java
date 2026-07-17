package by.manager.url.urlmanager.auth.service;

import by.manager.url.urlmanager.auth.dto.AuthRequestDTO;

public interface AuthService {
    String registerUser(AuthRequestDTO authRequestDTO);
    String loginUser(AuthRequestDTO authRequestDTO);
}
