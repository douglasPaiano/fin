package com.douglas.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.douglas.enums.CompraType;
import com.douglas.enums.EnumDefinitions;
import com.douglas.enums.PagamentoType;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "debitos")
public class DebitModel {

    private Integer Id;
    private InvoiceCycleModel cycle;
    private UserModel user;
    private BigDecimal value;
    private CompraType buyType;
    private String buyerName;
    private PagamentoType paymentType;
    private Integer installmentNumber;
    private String buyLocation;
    private LocalDate buyDate;

    public DebitModel(Integer id, InvoiceCycleModel cycle, UserModel user, BigDecimal value, CompraType buyType,
            String buyerName, PagamentoType paymentType, Integer installmentNumber, String buyLocation,
            LocalDate buyDate) {
        Id = id;
        this.cycle = cycle;
        this.user = user;
        this.value = value;
        this.buyType = buyType;
        this.buyerName = buyerName;
        this.paymentType = paymentType;
        this.installmentNumber = installmentNumber;
        this.buyLocation = buyLocation;
        this.buyDate = buyDate;
    }

    public DebitModel() {

    }

    public DebitModel(Integer id) {
        Id = id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    @JoinColumn(name = "id_ciclo", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    public InvoiceCycleModel getCycle() {
        return cycle;
    }

    public void setCycle(InvoiceCycleModel cycle) {
        this.cycle = cycle;
    }

    @JoinColumn(name = "id_usuario", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    @Column(name = "valor", nullable = false, precision = 15, scale = 2)
    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    @Column(name = "tipo_compra", nullable = false, length = 1)
    @Convert(converter = EnumDefinitions.CompraConverter.class)
    public CompraType getBuyType() {
        return buyType;
    }

    public void setBuyType(CompraType buyType) {
        this.buyType = buyType;
    }

    @Column(name = "nome_comprador", nullable = false, length = 50)
    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    @Column(name = "tipo_pagamento", nullable = false, length = 1)
    @Convert(converter = EnumDefinitions.PagamentoConverter.class)
    public PagamentoType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PagamentoType paymentType) {
        this.paymentType = paymentType;
    }

    @Column(name = "numero_parcelas")
    public Integer getInstallmentNumber() {
        return installmentNumber;
    }

    public void setInstallmentNumber(Integer installmentNumber) {
        this.installmentNumber = installmentNumber;
    }

    @Column(name = "local_compra", nullable = false, length = 100)
    public String getBuyLocation() {
        return buyLocation;
    }

    public void setBuyLocation(String buyLocation) {
        this.buyLocation = buyLocation;
    }

    @Column(name = "data_compra", nullable = false)
    public LocalDate getBuyDate() {
        return buyDate;
    }

    public void setBuyDate(LocalDate buyDate) {
        this.buyDate = buyDate;
    }

}
