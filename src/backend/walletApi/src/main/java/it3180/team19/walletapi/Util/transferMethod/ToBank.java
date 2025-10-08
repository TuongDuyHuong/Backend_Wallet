package it3180.team19.walletapi.Util.transferMethod;

import com.fasterxml.jackson.databind.ObjectMapper;
import it3180.team19.walletapi.Util.TransferUtil;
import it3180.team19.walletapi.domain.BankUser;
import it3180.team19.walletapi.repository.BankUserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component("toBank")
@Slf4j
public class ToBank implements TransferUtil {
    @Autowired
    private BankUserRepository bankUserRepository;

    @Override
    public void handleTransfer(Map<String, Object> params) {
        final ObjectMapper mapper = new ObjectMapper();
        Double amount = (Double.parseDouble(params.get("amount").toString()));
        try {
            var userTo = mapper.convertValue(params.get("userTo"), BankUser.class);
            BankUser user = bankUserRepository.findById(userTo.getId()).orElse(null);
            user.setBalance(userTo.getBalance() + amount);
            bankUserRepository.save(user);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
