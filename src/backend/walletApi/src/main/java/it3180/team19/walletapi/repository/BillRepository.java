package it3180.team19.walletapi.repository;

import it3180.team19.walletapi.domain.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Integer> {
    @Query("select b from Bill b where b.user.phoneNumber = :number")
    List<Bill> findAllByPhoneNumber(@Param("number")String phoneNumber);
}
