package global.chatbank.api;

import global.chatbank.dto.ApiResponse;
import global.chatbank.dto.SimpleResponse;
import global.chatbank.dto.request.SignUpRequest;
import global.chatbank.dto.response.AuthResponse;
import global.chatbank.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
@RequiredArgsConstructor
public class AuthApi {

    private final UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<ApiResponse<AuthResponse>> signUp(@Valid @RequestBody SignUpRequest signUpRequest) {
        AuthResponse authResponse = userService.signUp(signUpRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Пользователь успешно зарегистрирован", authResponse));
    }
}
