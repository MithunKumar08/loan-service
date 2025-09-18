package com.mithun.eureka.loan.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name="loan")
public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long loanId;

    @Column(name = "loan_type")
    @NotBlank(message = "LoanType must not be blank")
    private String loanType;

    @Column(name = "loan_interest")
    @NotBlank(message = "LoanInterest must not be blank")
    @Pattern(regexp = "^\\d+(\\.\\d+)?%?$",message = "Should be Valid Format")
    private String loanInterest;

//    @Column(name = "loan_term")
//    private String loanTerm;

    @Column(name = "loan_status")
    private String loanStatus;

    public LoanEntity(long loanId, String loanType, String loanInterest, String loanTerm, String loanStatus) {
        this.loanId = loanId;
        this.loanType = loanType;
        this.loanInterest = loanInterest;
        //this.loanTerm = loanTerm;
        this.loanStatus = loanStatus;
    }

    public LoanEntity() {
    }

    public long getLoanId() {
        return loanId;
    }

    public void setLoanId(long loanId) {
        this.loanId = loanId;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getLoanInterest() {
        return loanInterest;
    }

    public void setLoanInterest(String loanInterest) {
        this.loanInterest = loanInterest;
    }

//    public String getLoanTerm() {
//        return loanTerm;
//    }
//
//    public void setLoanTerm(String loanTerm) {
//        this.loanTerm = loanTerm;
//    }

    public String getLoanStatus() {
        return loanStatus;
    }

    public void setLoanStatus(String loanStatus) {
        this.loanStatus = loanStatus;
    }


}
