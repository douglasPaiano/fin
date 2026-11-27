package com.douglas.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.douglas.DTO.FixedExpensesDTO;
import com.douglas.enums.StateType;
import com.douglas.enums.TipoGastoType;
import com.douglas.manager.user.DefaultUserManager;
import com.douglas.model.FixedExpensesModel;
import com.douglas.repository.FixedExpensesRepository;
import com.douglas.service.FixedExpensesService;

@Controller
@RequestMapping("GastoFixo")
public class FixedExpensesPanelController {

    private final FixedExpensesRepository fixedExpensesRepository;
    private final DefaultUserManager defaultUserManager;
    private final FixedExpensesService fixedExpensesService;

    FixedExpensesPanelController(FixedExpensesRepository fixedExpensesRepository, DefaultUserManager defaultUserManager, FixedExpensesService fixedExpensesService) {
        this.fixedExpensesRepository = fixedExpensesRepository;
        this.defaultUserManager = defaultUserManager;
        this.fixedExpensesService = fixedExpensesService;
    }

    @GetMapping("")
    public ModelAndView loadList() {
        ModelAndView model = new ModelAndView("fixedExpensesPanelView");
        model.addObject("fixedExpenses",
                fixedExpensesRepository.findByUser(defaultUserManager.getLoggedUser()));
        model.addObject("fixedExpensesNew", new FixedExpensesDTO());
        model.addObject("tipoGastoEnum", TipoGastoType.values());
        return model;
    }

    @PostMapping("Cadastrar")
    public String register(@Validated FixedExpensesModel fixedExpensesNew) {
        if (fixedExpensesNew.getId() == null){
            fixedExpensesNew.setStateType(StateType.SIM);
            fixedExpensesNew.setUser(defaultUserManager.getLoggedUser());
            fixedExpensesNew.setStartDate(LocalDate.now());
        }
        fixedExpensesRepository.save(fixedExpensesNew);
        return "redirect:/GastoFixo";
    }

    @GetMapping("Deletar/{id}")
    public String deleteFixedExpense(@PathVariable("id") Integer id) {

        fixedExpensesRepository.deleteById(id);

        return "redirect:/GastoFixo";
    }

    @GetMapping("Editar/{id}")
    public ModelAndView editFixedExpenses(@PathVariable("id") Integer id) {
        ModelAndView model = new ModelAndView("fixedExpensesPanelView");
        model.addObject("fixedExpensesNew", fixedExpensesService.findByUserId(id));
        model.addObject("fixedExpenses",
                fixedExpensesRepository.findByUser_id(defaultUserManager.getLoggedUser().getId()));

        model.addObject("tipoGastoEnum", TipoGastoType.values());

        return model;
    }

    @PostMapping("Atualizar")
    public String updateFixedExpense(@Validated FixedExpensesDTO fixedExpensesDTO) {
        fixedExpensesService.updateFixedExpense(fixedExpensesDTO);

        return "redirect:/GastoFixo";
    }

}
