package com.douglas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.douglas.DTO.DebitDTO;
import com.douglas.manager.user.DefaultUserManager;
import com.douglas.model.DebitModel;
import com.douglas.model.InvoiceCycleModel;
import com.douglas.repository.DebitRepository;
import com.douglas.repository.InvoiceCycleRepository;

@Service
public class DebitService {

    private final DebitRepository debitRepository;
    private final InvoiceCycleRepository invoiceCycleRepository;
    private final DefaultUserManager defaultUserManager;

    DebitService(DebitRepository debitRepository, DefaultUserManager defaultUserManager, InvoiceCycleRepository invoiceCycleRepository) {
        this.debitRepository = debitRepository;
        this.defaultUserManager = defaultUserManager;
        this.invoiceCycleRepository = invoiceCycleRepository;
    }

    public List<DebitModel> debitList() {
        List<DebitModel> debitList = debitRepository.findAll();

        return debitList;
    }

    public List<InvoiceCycleModel> allCycleByUser() {

        List<InvoiceCycleModel> cycleList = invoiceCycleRepository
                .findByUser_Id(defaultUserManager.getLoggedUser().getId());

        return cycleList;
    }

    public String saveDebit(DebitDTO debit) {

        DebitModel debitModel = new DebitModel();
       
        debitModel.setId(debit.getId());
        debitModel.setCycle(invoiceCycleRepository.findByUser_Id(defaultUserManager.getLoggedUser().getId()).getFirst());
        debitModel.setUser(defaultUserManager.getLoggedUser());
        debitModel.setValue(debit.getValue());
        debitModel.setBuyType(debit.getBuyType());
        debitModel.setBuyerName(debit.getBuyerName());
        debitModel.setPaymentType(debit.getPaymentType());
        debitModel.setInstallmentNumber(debit.getInstallmentNumber());
        debitModel.setBuyLocation(debit.getBuyLocation());
        debitModel.setBuyDate(debit.getBuyDate());

        debitRepository.save(debitModel);

        return "redirect:/Debito";
    }

    public DebitModel editDebit(Integer id){

        DebitModel debitModel = new DebitModel();

        debitModel = debitRepository.findById(id).get();

        return debitModel;
    }

    public void deleteDebit(Integer id){

        debitRepository.deleteById(id);

    }

}
