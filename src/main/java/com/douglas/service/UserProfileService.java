package com.douglas.service;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.douglas.manager.user.DefaultUserManager;
import com.douglas.model.InvoiceCycleModel;
import com.douglas.repository.InvoiceCycleRepository;

@Service
public class UserProfileService {

    private final InvoiceCycleRepository invoiceCycleRepository;
    private final DefaultUserManager defaultUserManager;

    public UserProfileService(InvoiceCycleRepository invoiceCycleRepository, DefaultUserManager defaultUserManager) {
        this.invoiceCycleRepository = invoiceCycleRepository;
        this.defaultUserManager = defaultUserManager;
    }


    public InvoiceCycleModel findOneByUserId(){

        InvoiceCycleModel invoiceCycle = null;

        try {
        
            invoiceCycle = invoiceCycleRepository.findByUser_Id(defaultUserManager.getLoggedUser().getId()).getFirst();

        } catch (NoSuchElementException e) {
            
        }

        if (invoiceCycle == null) {
            
            return new InvoiceCycleModel();
        }else{
            return invoiceCycle;
        }

    }


    //adicinar return para verificar o status da operacao
    public void saveNewCycleModel(InvoiceCycleModel cycleModel){
        cycleModel.setUser(defaultUserManager.getLoggedUser());
        invoiceCycleRepository.save(cycleModel);
    }
}
