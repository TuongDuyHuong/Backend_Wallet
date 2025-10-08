package it3180.team19.walletapi.Util.transferMethod;

import com.fasterxml.jackson.databind.ObjectMapper;
import it3180.team19.walletapi.Util.TransferUtil;
import it3180.team19.walletapi.domain.Wallet;
import it3180.team19.walletapi.repository.WalletRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component("toWallet")
@Slf4j
public class ToWallet implements TransferUtil {
    @Autowired
    private WalletRepository walletRepository;

    @Override
    public void handleTransfer(Map<String, Object> params) {
        final ObjectMapper mapper = new ObjectMapper();
        Double amount = (Double.parseDouble(params.get("amount").toString()));

        try {
            var userTo = mapper.convertValue(params.get("userToW"), Wallet.class);
            Wallet wallet = walletRepository.findById(userTo.getId()).orElse(null);
            wallet.setAccountBalance(wallet.getAccountBalance() + amount);
            walletRepository.save(wallet);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
