package com.douglas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.douglas.DTO.DebitDTO;
import com.douglas.enums.CompraType;
import com.douglas.enums.PagamentoType;
import com.douglas.service.DebitService;


@Controller
@RequestMapping("Debito")
public class DebitPanelController {

    private final DebitService debitPanelService;

    DebitPanelController(DebitService debitPanelService) {
        this.debitPanelService = debitPanelService;
    }

    @GetMapping("")
    public ModelAndView loadList() {
        ModelAndView model = new ModelAndView("debitPanelView");
        model.addObject("newDebit", new DebitDTO()); // aqui precisa ser a dto e dps no service converter para model
        model.addObject("debit", debitPanelService.debitList());
        model.addObject("buyType", CompraType.values());
        model.addObject("paymentType", PagamentoType.values());
        model.addObject("allUserCycle", debitPanelService.allCycleByUser());

        return model;
    }

    @PostMapping("/Cadastro")
    public String saveDebit(@ModelAttribute DebitDTO dto) {

        return debitPanelService.saveDebit(dto);
    }

    @GetMapping("/Editar/{id}")
    public ModelAndView editDebit(@PathVariable("id") Integer id) {
        ModelAndView model = loadList();

        model.addObject("newDebit",debitPanelService.editDebit(id));
        
        return model;
    }
    

    @GetMapping("/Deletar/{id}")
    public String deleteDebit(@PathVariable("id") Integer id) {
        
        debitPanelService.deleteDebit(id);
        
        return "redirect:/Debito";
    }
    
}
