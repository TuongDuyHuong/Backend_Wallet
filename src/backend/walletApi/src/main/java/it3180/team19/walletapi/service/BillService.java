package it3180.team19.walletapi.service;

import it3180.team19.walletapi.Util.SecurityUtil;
import it3180.team19.walletapi.domain.Bill;
import it3180.team19.walletapi.domain.User;
import it3180.team19.walletapi.domain.Wallet;
import it3180.team19.walletapi.repository.BillRepository;
import it3180.team19.walletapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class BillService {
    private final BillRepository billRepository;
    private final UserRepository userRepository;
    public List<Bill> getAllBillByPhoneNumber() {
        final String userIdLogin = SecurityUtil.getCurrentUserLogin().orElse(null);
        User user = userRepository.findByUserId(userIdLogin);
        return billRepository.findAllByPhoneNumber(user.getPhoneNumber());
    }
}
