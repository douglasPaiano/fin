package com.douglas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.douglas.service.BillService;


@Controller
@RequestMapping("Bills")
public class billsPanelController {
    
    private final BillService billService;

    billsPanelController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping("")
    public ModelAndView loadAllbill() {
        ModelAndView model = new ModelAndView("billsPanelView");
        
        model.addObject("bills", billService.fillBillPanel());

        return model;
    }
    

}
