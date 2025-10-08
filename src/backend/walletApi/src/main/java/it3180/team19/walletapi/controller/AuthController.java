package it3180.team19.walletapi.controller;

import it3180.team19.walletapi.dto.ApiResponse;
import it3180.team19.walletapi.dto.request.LoginRequest;
import it3180.team19.walletapi.dto.request.RegistrationRequest;
import it3180.team19.walletapi.dto.response.LoginResponse;
import it3180.team19.walletapi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(@RequestBody RegistrationRequest request) {
        authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(ApiResponse.<Void>builder()
                .code(HttpStatus.CREATED.value())
                .message("Success")
                .build());
    }
    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request) {
        return ApiResponse.<LoginResponse>builder()
                .code(HttpStatus.OK.value())
                .message("Login success")
                .result(authService.login(request))
                .build();
    }
    @PostMapping("/logout")
    public ApiResponse<Void> logout(@RequestBody Map<String, String> params) {
        authService.logout(params.get("refreshToken"));
        return ApiResponse.<Void>builder()
                .code(HttpStatus.OK.value())
                .message("Success")
                .build();
    }


}
