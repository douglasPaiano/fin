package com.douglas.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.web.servlet.ModelAndView;

import com.douglas.manager.user.DefaultUserManager;
import com.douglas.model.BillModel;
import com.douglas.model.DebitModel;
import com.douglas.model.FixedExpensesModel;
import com.douglas.model.VariableIncomeModel;
import com.douglas.repository.DebitRepository;
import com.douglas.repository.FixedExpensesRepository;
import com.douglas.repository.InvoiceCycleRepository;
import com.douglas.repository.VariableIncomeRepository;
import com.douglas.utils.DateUtils;

@Service
public class StarterMenuService {

    private final VariableIncomeRepository variableIncomeRepository;
    private final DefaultUserManager defaultUserManager;
    private final InvoiceCycleRepository invoiceCycleRepository;
    private final FixedExpensesRepository fixedExpensesRepository;
    private final DebitRepository debitRepository;
    private final BillService billService;
    private final DateUtils dateUtils;

    StarterMenuService(BillService billService, VariableIncomeRepository variableIncomeRepository,
            InvoiceCycleRepository invoiceCycleRepository, DefaultUserManager defaultUserManager,
            FixedExpensesRepository fixedExpensesRepository, DebitRepository debitRepository, DateUtils dateUtils) {
        this.billService = billService;
        this.variableIncomeRepository = variableIncomeRepository;
        this.invoiceCycleRepository = invoiceCycleRepository;
        this.defaultUserManager = defaultUserManager;
        this.fixedExpensesRepository = fixedExpensesRepository;
        this.debitRepository = debitRepository;
        this.dateUtils = dateUtils;
    }

    public ModelAndView variableIncomeGetAll() {
        ModelMap model = new ModelMap();

        model.addAttribute("variableIncome",
                variableIncomeRepository.findByUser_id(defaultUserManager.getLoggedUser()));
        model.addAttribute("loggedUser", defaultUserManager.getLoggedUser().getName());
        return new ModelAndView("starterMenuView", model);
    }

    public Boolean verifyInvoiceCycleNotIsNull() {

        if (invoiceCycleRepository.findByUser(defaultUserManager.getLoggedUser()).isEmpty()) {

            return false;

        } else {

            return true;
        }

    }

    public BigDecimal variableIncomePeriodSum() {

        List<LocalDate> list = dateUtils.startEndDate();

        List<VariableIncomeModel> allVariableIncome = variableIncomeRepository
                .findByUser(defaultUserManager.getLoggedUser());

        List<VariableIncomeModel> filterAllVariableIncome = allVariableIncome.stream()
                .filter(dateRegister -> dateRegister.getRegistrationDate().isAfter(list.get(0))
                        && dateRegister.getRegistrationDate().isBefore(list.get(1)))
                .toList();

        BigDecimal totalSum = filterAllVariableIncome.stream().map(VariableIncomeModel::getValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalSum;
    }

    public List<VariableIncomeModel> variableIncomeLastFive() {

        List<LocalDate> list = dateUtils.startEndDate();

        List<VariableIncomeModel> variableIncome = variableIncomeRepository
                .findByUser(defaultUserManager.getLoggedUser()).stream()
                .filter(dateRegister -> dateRegister.getRegistrationDate().isAfter(list.get(0))
                        && dateRegister.getRegistrationDate().isBefore(list.get(1)))
                .toList();

        List<VariableIncomeModel> lastFive = new ArrayList<>();

        if (variableIncome.size() < 5) {

            return variableIncome;

        } else {

            for (int i = 1; i < 6; i++) {
                lastFive.add(variableIncome.get(variableIncome.size() - i));
            } // trocar para o stream.skip no futuro

            return lastFive;

        }
    }

    public List<FixedExpensesModel> fixesExpensesTopFiveExpenses() {

        List<FixedExpensesModel> topFive = fixedExpensesRepository
                .findByUser(defaultUserManager.getLoggedUser());

        topFive.sort(Comparator.comparing(FixedExpensesModel::getValue).reversed());

        return topFive;
    }

    public List<DebitModel> debitList() {

        return debitRepository.listAllDebitsForFiscalPeriod(defaultUserManager.getLoggedUserid(), dateUtils.startEndDate().get(0), dateUtils.startEndDate().get(1));
    }

    public BillModel fillBillPanel() {

        return billService.fillBillPanel();
    }

}
