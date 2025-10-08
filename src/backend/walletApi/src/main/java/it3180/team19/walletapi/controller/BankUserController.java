package it3180.team19.walletapi.controller;


import it3180.team19.walletapi.dto.ApiResponse;
import it3180.team19.walletapi.dto.request.BankUserCreationRequest;
import it3180.team19.walletapi.dto.response.BankUserResponse;
import it3180.team19.walletapi.service.BankUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/bankUser")
public class BankUserController {
    private final BankUserService bankUserService;

    @PostMapping("/save")
    @PreAuthorize("hasRole('manage_wallet')")
    public ResponseEntity<ApiResponse<Void>> register(@RequestBody BankUserCreationRequest request) {
        bankUserService.saveBankUsers(request);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(ApiResponse.<Void>builder()
                .code(HttpStatus.CREATED.value())
                .message("Success")
                .build()
        );
    }
    @DeleteMapping("/delete")
    @PreAuthorize("hasRole('manage_wallet')")
    public ApiResponse<Void> delete(@RequestParam String id) {
        bankUserService.deleteBank(id);
        return ApiResponse.<Void>builder()
                .code(HttpStatus.OK.value())
                .message("Success")
                .build();
    }


    @PostMapping("/list")
    @PreAuthorize("hasRole('manage_wallet')")
    public ApiResponse<List<BankUserResponse>> getList() {
        return ApiResponse.<List<BankUserResponse>>builder()
                .code(HttpStatus.OK.value())
                .message("Success")
                .result(bankUserService.getListBank())
                .build();
    }
}
