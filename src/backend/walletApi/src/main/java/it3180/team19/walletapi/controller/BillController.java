package it3180.team19.walletapi.controller;

import it3180.team19.walletapi.domain.Bill;
import it3180.team19.walletapi.dto.ApiResponse;
import it3180.team19.walletapi.service.BillService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bill")
public class BillController {
    private final BillService billService;


    @GetMapping
    @PreAuthorize("hasRole('manage_wallet')")
    public ApiResponse<List<Bill>> getAllBillsByPhoneNumber() {
        return ApiResponse.<List<Bill>>builder()
                .result(billService.getAllBillByPhoneNumber())
                .code(200)
                .build();
    }
}
