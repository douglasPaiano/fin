package com.douglas.model;

import java.math.BigDecimal;

import com.douglas.enums.EnumDefinitions;
import com.douglas.enums.MesFiscalType;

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
@Table(name = "contas")
public class BillModel {

    private Integer id;
    private InvoiceCycleModel cycle;
    private UserModel user;
    private BigDecimal fixedIncome;
    private BigDecimal variableIncome;
    private BigDecimal thirdPartyExpense;
    private BigDecimal fixedExpense;
    private BigDecimal variableExpense;
    private MesFiscalType fiscalMonth;
    private Integer fiscalYear;

    public BillModel() {
    }

    public BillModel(Integer id, InvoiceCycleModel cycle, UserModel user,
            BigDecimal fixedIncome, BigDecimal variableIncome,
            BigDecimal thirdPartyExpense, BigDecimal fixedExpense, BigDecimal variableExpense,
            MesFiscalType fiscalMonth, Integer fiscalYear) {
        this.id = id;
        this.cycle = cycle;
        this.user = user;
        this.fixedIncome = fixedIncome;
        this.variableIncome = variableIncome;
        this.thirdPartyExpense = thirdPartyExpense;
        this.fixedExpense = fixedExpense;
        this.variableExpense = variableExpense;
        this.fiscalMonth = fiscalMonth;
        this.fiscalYear = fiscalYear;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @JoinColumn(name = "ciclo", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    public InvoiceCycleModel getCycle() {
        return cycle;
    }

    public void setCycle(InvoiceCycleModel cycle) {
        this.cycle = cycle;
    }

    @JoinColumn(name = "usuario", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    @Column(name = "receita_fixa", precision = 15, scale = 2)
    public BigDecimal getFixedIncome() {
        return fixedIncome;
    }

    public void setFixedIncome(BigDecimal fixedIncome) {
        this.fixedIncome = fixedIncome;
    }

    @Column(name = "receita_variavel", precision = 15, scale = 2)
    public BigDecimal getVariableIncome() {
        return variableIncome;
    }

    public void setVariableIncome(BigDecimal variableIncome) {
        this.variableIncome = variableIncome;
    }

    @Column(name = "gasto_terceiros", precision = 15, scale = 2)
    public BigDecimal getThirdPartyExpense() {
        return thirdPartyExpense;
    }

    public void setThirdPartyExpense(BigDecimal thirdPartyExpense) {
        this.thirdPartyExpense = thirdPartyExpense;
    }

    @Column(name = "gasto_fixo", precision = 15, scale = 2)
    public BigDecimal getFixedExpense() {
        return fixedExpense;
    }

    public void setFixedExpense(BigDecimal fixedExpense) {
        this.fixedExpense = fixedExpense;
    }

    @Column(name = "gasto_variavel", precision = 15, scale = 2)
    public BigDecimal getVariableExpense() {
        return variableExpense;
    }

    public void setVariableExpense(BigDecimal variableExpense) {
        this.variableExpense = variableExpense;
    }

    @Column(name = "mes_fiscal", nullable = false, length = 2)
    @Convert(converter = EnumDefinitions.MesFiscalConverter.class)
    public MesFiscalType getFiscalMonth() {
        return fiscalMonth;
    }

    public void setFiscalMonth(MesFiscalType fiscalMonth) {
        this.fiscalMonth = fiscalMonth;
    }

    @Column(name = "ano_fiscal", nullable = false)
    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

}
