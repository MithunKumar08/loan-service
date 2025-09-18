package com.mithun.eureka.loan.customAnnotation;

import com.mithun.eureka.loan.repo.LoanRepo;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

public class LoanStatusValidation implements ConstraintValidator<MyCustomAnnotation,String> {

    @Autowired
    LoanRepo loanRepo;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(loanRepo.findByLoanStatus(value).isEmpty())
            return true;
        return false;
    }
}
