package com.douglas.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.douglas.enums.EnumDefinitions;
import com.douglas.enums.StateType;
import com.douglas.enums.TipoGastoType;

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
@Table(name = "gastos_fixos")
public class FixedExpensesModel {

    private Integer id;
    private UserModel user;
    private TipoGastoType expenseType;
    private StateType stateType;
    private BigDecimal value;
    private String local;
    private LocalDate startDate;
    private LocalDate endDate;

    public FixedExpensesModel() {
    }

    public FixedExpensesModel(Integer id, UserModel user, TipoGastoType expenseType, StateType stateType,
            BigDecimal value, String local, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.user = user;
        this.expenseType = expenseType;
        this.stateType = stateType;
        this.value = value;
        this.local = local;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @JoinColumn(name = "usuario", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    @Column(name = "tipo_gasto", nullable = false, length = 1)
    @Convert(converter = EnumDefinitions.TipoGastoConverter.class)
    public TipoGastoType getExpenseType() {
        return expenseType;
    }

    public void setExpenseType(TipoGastoType expenseType) {
        this.expenseType = expenseType;
    }

    @Column(name = "ativo", nullable = false, length = 1)
    @Convert(converter = EnumDefinitions.EstadoCoverter.class)
    public StateType getStateType() {
        return stateType;
    }

    public void setStateType(StateType stateType) {
        this.stateType = stateType;
    }

    @Column(name = "valor", nullable = false, precision = 15, scale = 2)
    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    @Column(name = "local", nullable = false, length = 50)
    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    @Column(name = "data_inicial", nullable = false)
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

}
