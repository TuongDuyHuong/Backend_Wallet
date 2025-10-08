package it3180.team19.walletapi.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nimbusds.jose.*;

import it3180.team19.walletapi.Exception.AppException;
import it3180.team19.walletapi.Util.SecurityUtil;
import it3180.team19.walletapi.Util.TransferUtil;
import it3180.team19.walletapi.Util.transferMethod.ToBank;
import it3180.team19.walletapi.Util.transferMethod.ToWallet;
import it3180.team19.walletapi.domain.BankUser;
import it3180.team19.walletapi.domain.Wallet;
import it3180.team19.walletapi.dto.request.TransferMoneyRequest;

import it3180.team19.walletapi.repository.BankUserRepository;
import it3180.team19.walletapi.repository.UserRepository;
import it3180.team19.walletapi.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransferService {
    private final BankUserRepository bankUserRepository;
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final ApplicationContext context;

    @Transactional
    public Map<String, Object> handlePreTransfer(TransferMoneyRequest request) throws JOSEException {
        final String userIdLogin = SecurityUtil.getCurrentUserLogin().orElse(null);
        Wallet walletUserFrom = userRepository.getWalletByUserId(userIdLogin);
        String phoneNumberFrom = userRepository.findByWalletId(walletUserFrom.getId()).getPhoneNumber();
        Object userTo;
        String numberTo;
        String nameTo = "";
        Map<String, Object> params = new HashMap<>();
        if (walletUserFrom.getAccountBalance() < request.getAmount()) {
            throw new AppException(HttpStatus.NOT_IMPLEMENTED.value(), "Insufficient balance!");
        }
        if (request.getType() == 1) {
            if (!bankUserRepository.existByNumberAccountAndCode(request.getAccountNumber(), request.getBankCode())) {
                throw new AppException(HttpStatus.NOT_FOUND.value(), "Account number not exist!");
            }
            userTo = bankUserRepository.findByNumberAccountAndBankCode(request.getAccountNumber(), request.getBankCode());
            numberTo = ((BankUser) userTo).getUser().getPhoneNumber();
            nameTo = ((BankUser) userTo).getUser().getFullName();
            params.put("userTo", userTo);

        } else {
            userTo = userRepository.getWalletByPhoneNumber(request.getAccountNumber());
            numberTo =request.getAccountNumber();
            nameTo = userRepository.findByWalletId(((Wallet) userTo).getId()).getFullName();
            params.put("userToW", userTo);

        }


        params.put("type", request.getType());
        params.put("nameTo", nameTo);
        
        params.put("numberTo", numberTo);
        params.put("numberFrom", phoneNumberFrom);
        params.put("userFrom", walletUserFrom);
        params.put("amount", request.getAmount());

        return params;
    }

    public void transfer(Map<String, Object> params) {
        //transfer
        final ObjectMapper mapper = new ObjectMapper(); // jackson's objectmapper
        var userFrom = mapper.convertValue(params.get("userFrom"), Wallet.class);
        Double amount = (Double.parseDouble(params.get("amount").toString()));
        userFrom.setAccountBalance(userFrom.getAccountBalance() - amount);
        walletRepository.save(userFrom);

        TransferUtil transferUtil = switch (Integer.parseInt(params.get("type").toString())) {
            case 0 -> context.getBean(ToWallet.class);
            case 1 -> context.getBean(ToBank.class);
            default -> null;
        };
        transferUtil.handleTransfer(params);

    }


    public void recharge(String bankUserId, String amount) {
        final String userIdLogin = SecurityUtil.getCurrentUserLogin().orElse(null);
        Wallet walletCurrent = userRepository.getWalletByUserId(userIdLogin);

        var bankUser = bankUserRepository.findById(Long.valueOf(bankUserId)).orElse(null);
        if(bankUser != null) {
            if(bankUser.getBalance() < Double.parseDouble(amount)) {
                throw new AppException(HttpStatus.NOT_IMPLEMENTED.value(), "Insufficient balance!");
            }
            bankUser.setBalance(bankUser.getBalance() - Double.parseDouble(amount));
            bankUserRepository.save(bankUser);
        }else{
            throw new AppException(HttpStatus.NOT_FOUND.value(), "Account number not exist!");
        }
        walletCurrent.setAccountBalance(walletCurrent.getAccountBalance() + Double.parseDouble(amount));
        walletRepository.save(walletCurrent);


    }


}
