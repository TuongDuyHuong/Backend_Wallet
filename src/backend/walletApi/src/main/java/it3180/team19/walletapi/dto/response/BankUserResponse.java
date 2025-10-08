package it3180.team19.walletapi.dto.response;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class BankUserResponse {
    private String id;
    private String numberAccount;
    private String code;
    private Double balance;
    private String bankName;

}
