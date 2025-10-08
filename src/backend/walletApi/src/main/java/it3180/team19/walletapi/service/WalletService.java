package it3180.team19.walletapi.service;

import it3180.team19.walletapi.Util.EncryptBase64;
import it3180.team19.walletapi.Util.SecurityUtil;
import it3180.team19.walletapi.domain.User;
import it3180.team19.walletapi.domain.Wallet;
import it3180.team19.walletapi.repository.UserRepository;
import it3180.team19.walletapi.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class WalletService {
    private final UserRepository userRepository;

    public Map<String, Object> getWalletById(){
        Map<String, Object> wallet = new HashMap<>();
        final String userIdLogin = SecurityUtil.getCurrentUserLogin().orElse(null);
        Wallet walletLogin = userRepository.getWalletByUserId(userIdLogin);
        String name = userRepository.findByWalletId(walletLogin.getId()).getFullName();
        walletLogin.setUsername(name);
        String phoneNumber = userRepository.findByWalletId(walletLogin.getId()).getPhoneNumber();
        wallet.put("id", walletLogin.getId());
        wallet.put("username", walletLogin.getUsername());
        wallet.put("accountBalance", walletLogin.getAccountBalance());
        wallet.put("transactions", walletLogin.getTransactions());
        wallet.put("phoneNumber", phoneNumber);
        return wallet;
    }
}
