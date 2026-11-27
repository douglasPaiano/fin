package com.douglas.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.douglas.enums.ActiveType;
import com.douglas.enums.CompraType;
import com.douglas.enums.MesFiscalType;
import com.douglas.enums.StateType;
import com.douglas.manager.user.DefaultUserManager;
import com.douglas.model.BillModel;
import com.douglas.model.UserModel;
import com.douglas.repository.BillRepository;
import com.douglas.repository.DebitRepository;
import com.douglas.repository.FixedExpensesRepository;
import com.douglas.repository.FixedIncomeRepository;
import com.douglas.repository.InvoiceCycleRepository;
import com.douglas.repository.VariableIncomeRepository;
import com.douglas.utils.DateUtils;

@Service
public class BillService {

    private final FixedExpensesRepository fixedExpensesRepository;
    private final FixedIncomeRepository fixedIncomeRepository;
    private final VariableIncomeRepository variableIncomeRepository;
    private final DefaultUserManager defaultUserManager;
    private final BillRepository billRepository;
    private final DateUtils dateUtils;
    private final DebitRepository debitRepository;
    private final InvoiceCycleRepository invoiceCycleRepository;

    public BillService(DefaultUserManager defaultUserManager, BillRepository billRepository, DateUtils dateUtils,
            VariableIncomeRepository variableIncomeRepository, DebitRepository debitRepository, FixedIncomeRepository fixedIncomeRepository, FixedExpensesRepository fixedExpensesRepository, InvoiceCycleRepository invoiceCycleRepository) {
        this.defaultUserManager = defaultUserManager;
        this.billRepository = billRepository;
        this.dateUtils = dateUtils;
        this.variableIncomeRepository = variableIncomeRepository;
        this.debitRepository = debitRepository;
        this.fixedIncomeRepository = fixedIncomeRepository;
        this.fixedExpensesRepository = fixedExpensesRepository;
        this.invoiceCycleRepository = invoiceCycleRepository;
    }

    

    public BillModel fillBillPanel() {

        verifyBillIsNotNull(defaultUserManager.getLoggedUser());

        List<Integer> fiscalDate = dateUtils.fiscalDate();
        List<LocalDate> fiscalPeriod = dateUtils.startEndDate();
        Integer userLogged = defaultUserManager.getLoggedUserid();

        BillModel bill = billRepository.findByFiscalDate(userLogged,
                MesFiscalType.fromId(fiscalDate.get(0)), fiscalDate.get(1));

        bill.setVariableIncome(variableIncomeRepository.sumValueByUserIdAndFiscalPeriod(
                userLogged, fiscalPeriod.get(0), fiscalPeriod.get(1)));
        bill.setVariableExpense(debitRepository.sumOwnExpenseForFiscalPeriod(userLogged,CompraType.PROPRIA, fiscalPeriod.get(0),
                fiscalPeriod.get(1)));
        bill.setThirdPartyExpense(debitRepository.sumOwnExpenseForFiscalPeriod(userLogged,CompraType.TERCEIROS, fiscalPeriod.get(0),
                fiscalPeriod.get(1)));
        bill.setFixedIncome(fixedIncomeRepository.sumFixedIncomeForUserAndActiveType(userLogged, ActiveType.Y));
        bill.setFixedExpense(fixedExpensesRepository.sumValueByUserIdAndStateType(userLogged, StateType.SIM));

        return bill;
    }

    public void saveBill() {
        BillModel bill = new BillModel();
        bill.setUser(defaultUserManager.getLoggedUser());
        bill.setCycle(invoiceCycleRepository.findByUser_Id(defaultUserManager.getLoggedUserid()).getFirst());
        bill.setFiscalMonth(dateUtils.currentFiscalMonth());
        bill.setFiscalYear(dateUtils.currentFiscalYear());

        billRepository.save(bill);

    }

    public void verifyBillIsNotNull(UserModel user){

        if (billRepository.findByFiscalDate(user.getId(),MesFiscalType.fromId(dateUtils.fiscalDate().get(0)), dateUtils.fiscalDate().get(1)) == null) {
                saveBill();
        }

        
    }

}
