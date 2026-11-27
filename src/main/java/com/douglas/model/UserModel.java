package com.douglas.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
@NamedEntityGraph(name = "userWithFixedIncome", attributeNodes = {
        @NamedAttributeNode("fixedIncome")
})
public class UserModel {

    private Integer id;
    private LocalDate registrationDate;
    private String name;
    private String rgCpfCnpj;
    private List<FixedIncomeModel> fixedIncome = new ArrayList<>();
    private String user;
    private String email;
    private LocalDate deactivationDate;

    public UserModel() {
    }

    public UserModel(Integer id, LocalDate registrationDate, String name, String rgCpfCnpj,
            List<FixedIncomeModel> fixedIncome,
            String user, String email, LocalDate deactivationDate) {
        this.id = id;
        this.registrationDate = registrationDate;
        this.name = name;
        this.rgCpfCnpj = rgCpfCnpj;
        this.fixedIncome = fixedIncome;
        this.user = user;
        this.email = email;
        this.deactivationDate = deactivationDate;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Column(name = "data_cadastro", nullable = false)
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    @Column(name = "nome", nullable = false, length = 150)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "rg_cpf_cnpj", nullable = false, unique = true, length = 14)
    public String getRgCpfCnpj() {
        return rgCpfCnpj;
    }

    public void setRgCpfCnpj(String rgCpfCnpj) {
        this.rgCpfCnpj = rgCpfCnpj;
    }

    @Column(name = "usuario", nullable = false, unique = true, length = 50)
    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    @Column(name = "email", nullable = false,unique = true,length = 100)
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Column(name = "data_desativacao")
    public LocalDate getDeactivationDate() {
        return deactivationDate;
    }

    public void setDeactivationDate(LocalDate deactivationDate) {
        this.deactivationDate = deactivationDate;
    }

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<FixedIncomeModel> getFixedIncome() {
        return fixedIncome;
    }

    public void setFixedIncome(List<FixedIncomeModel> fixedIncome) {
        this.fixedIncome = fixedIncome;
    }

}
