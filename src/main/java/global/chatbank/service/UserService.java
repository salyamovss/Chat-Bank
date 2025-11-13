package global.chatbank.service;

import global.chatbank.dto.SimpleResponse;
import global.chatbank.dto.request.SignInRequest;
import global.chatbank.dto.request.SignUpRequest;
import global.chatbank.dto.response.AuthResponse;
import org.apache.coyote.BadRequestException;

public interface UserService {
    AuthResponse signUp(SignUpRequest signUpRequest);
    AuthResponse signIn(SignInRequest signInRequest) throws BadRequestException;
}
