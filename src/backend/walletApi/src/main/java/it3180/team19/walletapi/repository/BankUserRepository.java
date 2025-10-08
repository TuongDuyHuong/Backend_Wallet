package it3180.team19.walletapi.repository;

import it3180.team19.walletapi.domain.BankUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BankUserRepository extends JpaRepository<BankUser, Long> {
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM BankUser a WHERE a.numberAccount = :number AND a.bank.code = :code")
    boolean existByNumberAccountAndCode(@Param("number") String number, @Param("code") String code);

    BankUser findByNumberAccountAndBankCode(String number, String bankCode);

    @Query("select a from BankUser a where a.user.phoneNumber = :number")
    List<BankUser> findByPhoneNumber(@Param("number") String phoneNumber);

}

