package ru.vlsu.kpp.DemoApp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vlsu.kpp.DemoApp.service.Imp.*;
import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.*;
import ru.vlsu.kpp.DemoApp.repository.*;
import ru.vlsu.kpp.DemoApp.util.*;

@Service
public class MerchantsService implements MerchantsServiceImp{
    @Autowired
    private MerchantsRepository merchantsRepository; 



        public Merchants find(HttpSession session) {
        Merchants merchants=new Merchants();
        Object loginObj = session.getAttribute("MerchantsId");
        int merchantsId = 0; 
        if (loginObj instanceof Integer) { 
            merchantsId = (Integer) loginObj;
            merchants=merchantsRepository.findById(merchantsId);
        return merchants;
        }
    else {
        return merchants;
    }
    }
    
    public String save (Merchants merchants){
        List<Merchants> mList= merchantsRepository.findAll();
        for(Merchants m : mList){
            if (m.getUsername().equals(merchants.getUsername())) {
                return  "false"; 
            }
        }
        merchantsRepository.create(merchants);
        return "true";
    }

    public String update (Merchants merchants){
        List<Merchants> merchantses=merchantsRepository.findAll();
        if(!merchantsRepository.findById(merchants.getId()).getUsername().equals(merchants.getUsername())){
        for(Merchants m :merchantses){
            if (m.getUsername().equals(merchants.getUsername())) {
                return  "false"; 
            }
        }
    }
    merchantsRepository.update(merchants);
        return "true";
    }
}