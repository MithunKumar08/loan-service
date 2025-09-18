package com.mithun.eureka.loan.repo;

import com.mithun.eureka.loan.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepo extends JpaRepository<LoanEntity,Integer> {

    List<LoanEntity> findByLoanStatus(String loanStatus);
}
