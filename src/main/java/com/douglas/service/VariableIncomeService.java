package com.douglas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.douglas.manager.user.DefaultUserManager;
import com.douglas.model.VariableIncomeModel;
import com.douglas.repository.UserRepository;
import com.douglas.repository.VariableIncomeRepository;
import com.douglas.utils.DateUtils;

@Service
public class VariableIncomeService {

    private final VariableIncomeRepository variableIncomeRepository;
    private final DefaultUserManager defaultUserManager;
    private final UserRepository userRepository;
    private final DateUtils dateUtils;

    VariableIncomeService(VariableIncomeRepository variableIncomeRepository, DefaultUserManager defaultUserManager, UserRepository userRepository, DateUtils dateUtils) {
        this.variableIncomeRepository = variableIncomeRepository;
        this.defaultUserManager = defaultUserManager;
        this.userRepository = userRepository;
        this.dateUtils = dateUtils;
    }

    public void saveOrUpdateVariableIncome(VariableIncomeModel variableIncome) {

        if (variableIncome.getUser() == null) {
            variableIncome.setUser(userRepository.findById(defaultUserManager.getLoggedUser().getId()).orElse(null));
        }
        variableIncomeRepository.save(variableIncome);
    }

    public List<VariableIncomeModel> listAllVariableIncome() {

        return variableIncomeRepository.findAll().stream().filter(
                variable -> variable.getUser().getId().equals(defaultUserManager.getLoggedUser().getId()) && dateUtils.isBetween(variable.getRegistrationDate()))
                .collect(Collectors.toList());
    }

    public VariableIncomeModel selectById(String id) {

        VariableIncomeModel model = variableIncomeRepository.findById(Integer.valueOf(id)).get();

        return model;
    }

    public void deleteVariableIncome(String id){

        variableIncomeRepository.deleteById(Integer.valueOf(id));

    }

   

}
