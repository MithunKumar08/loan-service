package com.mithun.eureka.loan.controller;

import com.mithun.eureka.loan.entity.ConvertedLoan;
import com.mithun.eureka.loan.entity.LoanEntity;
import com.mithun.eureka.loan.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("loan")
public class LoanController {

    @Autowired
    LoanService loanService;

    @GetMapping("getAll")
    public List<ConvertedLoan> getAllLoanDetails(){
        return loanService.getLoanDetails();
    }

    @PostMapping("add")
    public LoanEntity addLoanData(@Valid @RequestBody LoanEntity loanData){
        return loanService.addLoanData(loanData);
    }

}
