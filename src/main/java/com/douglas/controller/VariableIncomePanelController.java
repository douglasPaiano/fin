package com.douglas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.douglas.model.VariableIncomeModel;
import com.douglas.service.VariableIncomeService;

@Controller
@RequestMapping("ReceitaVariavel")
public class VariableIncomePanelController {

    private final VariableIncomeService variableIncomePanelService;

    VariableIncomePanelController(VariableIncomeService variableIncomePanelService) {
        this.variableIncomePanelService = variableIncomePanelService;
    }

    @PostMapping("/Cadastrar")
    public String variableIncomeRegisterSave(@Validated VariableIncomeModel variableIncome) {
        variableIncomePanelService.saveOrUpdateVariableIncome(variableIncome);
        return "redirect:/ReceitaVariavel/Lista";
    }

    @GetMapping("/Lista")
    public ModelAndView listAllVariableIncome() {
        ModelAndView model = new ModelAndView("variableIncomePanelView");
        model.addObject("variableIncomeEdit", new VariableIncomeModel());
        model.addObject("variableIncome", variableIncomePanelService.listAllVariableIncome());
        return model;
    }

    @GetMapping("/Editar/{id}")
    public ModelAndView editVariableIncome(@PathVariable("id") String id) {
        ModelAndView model = new ModelAndView("variableIncomePanelView");
        model.addObject("variableIncomeEdit",
                variableIncomePanelService.selectById(id));
        model.addObject("variableIncome",
                variableIncomePanelService.listAllVariableIncome());
        return model;
    }

    @GetMapping("/Deletar/{id}")
    public String deleteVariableIncome(@PathVariable("id") String id) {

        variableIncomePanelService.deleteVariableIncome(id);

        return "redirect:/ReceitaVariavel/Lista";
    }

}
