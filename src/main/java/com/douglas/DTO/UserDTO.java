package com.douglas.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

public class UserDTO {

    private String name;
    private String rgCpfCnpj;
    private BigDecimal fixedIncome;
    private String user;
    private String email;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deactivateDate;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRgCpfCnpj() {
        return rgCpfCnpj;
    }

    public void setRgCpfCnpj(String rgCpfCnpj) {
        this.rgCpfCnpj = rgCpfCnpj;
    }

    public BigDecimal getFixedIncome() {
        return fixedIncome;
    }

    public void setFixedIncome(BigDecimal fixedIncome) {
        this.fixedIncome = fixedIncome;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDeactivateDate() {
        return deactivateDate;
    }

    public void setDeactivateDate(LocalDate deactivateDate) {
        this.deactivateDate = deactivateDate;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
}
