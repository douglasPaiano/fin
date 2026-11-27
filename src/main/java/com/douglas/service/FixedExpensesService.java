package com.douglas.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.douglas.DTO.FixedExpensesDTO;
import com.douglas.enums.StateType;
import com.douglas.manager.user.DefaultUserManager;
import com.douglas.model.FixedExpensesModel;
import com.douglas.repository.FixedExpensesRepository;

@Service
public class FixedExpensesService {

    private final FixedExpensesRepository fixedExpensesRepository;
    private final DefaultUserManager defaultUserManager;

    FixedExpensesService(FixedExpensesRepository fixedExpensesRepository, DefaultUserManager defaultUserManager) {
        this.fixedExpensesRepository = fixedExpensesRepository;
        this.defaultUserManager = defaultUserManager;
    }

    public FixedExpensesModel findByUserId(Integer Id) {

        FixedExpensesModel model = fixedExpensesRepository.findByUser_id(defaultUserManager.getLoggedUser().getId())
                .get(0);

        return model;
    }

    public FixedExpensesModel DTOToModel(FixedExpensesDTO fixedExpensesDTO) {

        FixedExpensesModel fixedExpensesModel = new FixedExpensesModel();

        fixedExpensesModel.setId(fixedExpensesDTO.getId());
        fixedExpensesModel.setStateType(StateType.SIM);
        fixedExpensesModel.setUser(defaultUserManager.getLoggedUser());
        fixedExpensesModel.setExpenseType(fixedExpensesDTO.getExpenseType());
        fixedExpensesModel.setLocal(fixedExpensesDTO.getLocal());
        fixedExpensesModel.setStartDate(fixedExpensesDTO.getStartDate());
        fixedExpensesModel.setValue(fixedExpensesDTO.getValue());
        fixedExpensesModel.setStartDate(LocalDate.now());

        return fixedExpensesModel;
    }

    public FixedExpensesModel updateFixedExpense(FixedExpensesDTO fixedExpensesDTO) {

        FixedExpensesModel newFixedExpensesModel = DTOToModel(fixedExpensesDTO);

        return fixedExpensesRepository.save(newFixedExpensesModel);
    }

}
