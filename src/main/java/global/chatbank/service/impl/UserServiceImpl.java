package global.chatbank.service.impl;

import global.chatbank.config.jwt.JwtService;
import global.chatbank.dto.SimpleResponse;
import global.chatbank.dto.request.SignInRequest;
import global.chatbank.dto.request.SignUpRequest;
import global.chatbank.dto.response.AuthResponse;
import global.chatbank.entities.User;
import global.chatbank.enums.Role;
import global.chatbank.exceptions.AlreadyExistException;
import global.chatbank.exceptions.BadRequestException;
import global.chatbank.exceptions.NotFoundException;
import global.chatbank.repository.UserRepo;
import global.chatbank.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public AuthResponse signUp(SignUpRequest signUpRequest) {
        Optional<User> userRepoByPhoneNumber = userRepo.findUserByPhoneNumber(signUpRequest.getPhoneNumber());
        if(userRepoByPhoneNumber.isPresent()) {
            throw new AlreadyExistException("пользователь с таким телефоном номером уже существует");
        }

        Optional<User> userByEmail = userRepo.findByEmail(signUpRequest.getEmail());
        if (userByEmail.isPresent()) {
            throw new AlreadyExistException("User with email '" + signUpRequest.getEmail() + "' already exist");
        }
        if (signUpRequest.getPassword().length() < 8) {
            throw new BadCredentialsException("Password too short");
        }

        User user = User.builder()
                .name(signUpRequest.getName())
                .phoneNumber(signUpRequest.getPhoneNumber())
                .bio(signUpRequest.getBio())
                .email(signUpRequest.getEmail())
                .password(passwordEncoder.encode(signUpRequest.getPassword()))
                .role(Role.ADMIN)
                .build();

        userRepo.save(user);

        return new AuthResponse(user.getId(), user.getEmail(), jwtService.generateToken(user),user.getPhotoUrl());
    }

    @Override
    public AuthResponse signIn(SignInRequest signInRequest) {
        User user = userRepo.findUserByPhoneNumber(signInRequest.getPhoneNumber())
                .orElseThrow(() -> new NotFoundException("телефон номер не найдено попробуй укош заново"));

        if (!passwordEncoder.matches(signInRequest.getPassword(), user.getPassword())) {
            throw new BadRequestException("неверный пароль");
        }
        return new AuthResponse(user.getId(), user.getEmail(), jwtService.generateToken(user), user.getPhotoUrl());
    }

}
