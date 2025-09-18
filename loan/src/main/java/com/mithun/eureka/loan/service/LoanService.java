package com.mithun.eureka.loan.service;

import com.mithun.eureka.loan.entity.ConvertedLoan;
import com.mithun.eureka.loan.entity.LoanEntity;
import com.mithun.eureka.loan.repo.LoanRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanService {

    @Autowired
    LoanRepo loanRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<ConvertedLoan> getLoanDetails(){
        List<LoanEntity> entityLoan = loanRepo.findAll();
        return entityLoan.stream()
                .map(ent -> modelMapper.map(ent,ConvertedLoan.class))
                .collect(Collectors.toList());
    }

    public LoanEntity addLoanData(LoanEntity loanData) {
        return loanRepo.save(loanData);
    }
}
