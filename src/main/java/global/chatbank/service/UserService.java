package global.chatbank.service;

import global.chatbank.dto.SimpleResponse;
import global.chatbank.dto.request.SignUpRequest;
import global.chatbank.dto.response.AuthResponse;

public interface UserService {
    AuthResponse signUp(SignUpRequest signUpRequest);
}
