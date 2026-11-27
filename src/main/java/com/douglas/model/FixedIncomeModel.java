package com.douglas.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.douglas.enums.ActiveType;
import com.douglas.enums.EnumDefinitions;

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
@Table(name = "renda_fixa")
public class FixedIncomeModel {

    private Integer id;
    private UserModel user;
    private ActiveType active;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal income;

    public FixedIncomeModel() {
    }

    public FixedIncomeModel(Integer id, UserModel user, ActiveType active, LocalDate startDate, LocalDate endDate,
            BigDecimal income) {
        this.id = id;
        this.user = user;
        this.active = active;
        this.startDate = startDate;
        this.endDate = endDate;
        this.income = income;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @JoinColumn(name = "user", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    @Column(name = "ativo", nullable = false, length = 1)
    @Convert(converter = EnumDefinitions.ActiveTypeConverter.class)
    public ActiveType getActive() {
        return active;
    }

    public void setActive(ActiveType active) {
        this.active = active;
    }

    @Column(name = "data_inicial")
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Column(name = "data_final")
    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Column(name = "receita_fixa", nullable = false, precision = 15, scale = 2)
    public BigDecimal getIncome() {
        return income;
    }

    public void setIncome(BigDecimal income) {
        this.income = income;
    }

}
