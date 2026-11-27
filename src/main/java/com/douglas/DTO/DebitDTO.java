package com.douglas.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.douglas.enums.CompraType;
import com.douglas.enums.PagamentoType;

public class DebitDTO {

    private Integer id;
    private Integer user;
    private BigDecimal value;
    private CompraType buyType;
    private String buyerName;
    private PagamentoType paymentType;
    private Integer installmentNumber;
    private String buyLocation;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate buyDate;

    

    public Integer getUser() {
        return user;
    }

    public void setUser(Integer user) {
        this.user = user;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public CompraType getBuyType() {
        return buyType;
    }

    public void setBuyType(CompraType buyType) {
        this.buyType = buyType;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public PagamentoType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PagamentoType paymentType) {
        this.paymentType = paymentType;
    }

    public Integer getInstallmentNumber() {
        return installmentNumber;
    }

    public void setInstallmentNumber(Integer installmentNumber) {
        this.installmentNumber = installmentNumber;
    }

    public String getBuyLocation() {
        return buyLocation;
    }

    public void setBuyLocation(String buyLocation) {
        this.buyLocation = buyLocation;
    }

    public LocalDate getBuyDate() {
        return buyDate;
    }

    public void setBuyDate(LocalDate buyDate) {
        this.buyDate = buyDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

}
