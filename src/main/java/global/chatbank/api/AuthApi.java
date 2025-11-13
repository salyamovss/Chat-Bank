package global.chatbank.api;

import global.chatbank.dto.ApiResponse;
import global.chatbank.dto.SimpleResponse;
import global.chatbank.dto.request.SignInRequest;
import global.chatbank.dto.request.SignUpRequest;
import global.chatbank.dto.response.AuthResponse;
import global.chatbank.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Конечные точки для аутентификации и регистрации пользователей.")
public class AuthApi {

    private final UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<ApiResponse<AuthResponse>> signUp(@Valid @RequestBody SignUpRequest signUpRequest) {
        AuthResponse authResponse = userService.signUp(signUpRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Пользователь успешно зарегистрирован", authResponse));
    }

    @Operation(summary = "Sign in", description = "Аутентифицировать пользователя и вернуть JWT-токен.")
    @PostMapping("/sign-in")
    public AuthResponse signIn(@RequestBody SignInRequest request) throws BadRequestException {
        return userService.signIn(request);
    }
}
