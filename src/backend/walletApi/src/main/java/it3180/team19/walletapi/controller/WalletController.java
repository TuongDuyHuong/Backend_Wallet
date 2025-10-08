package it3180.team19.walletapi.controller;

import it3180.team19.walletapi.domain.Wallet;
import it3180.team19.walletapi.dto.ApiResponse;
import it3180.team19.walletapi.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/wallet")
public class WalletController {
    private final WalletService walletService;

    @GetMapping("/account")
    @PreAuthorize("hasRole('manage_wallet')")
    public ApiResponse<Map<String, Object>> getAccount() {
        return ApiResponse.<Map<String, Object>>builder()
                .code(200)
                .message("success")
                .result(walletService.getWalletById())
                .build();
    }
}
