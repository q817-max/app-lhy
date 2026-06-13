package ru.vlsu.kpp.DemoApp.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.service.Imp.*;
import ru.vlsu.kpp.DemoApp.repository.*;
import ru.vlsu.kpp.DemoApp.model.*;

@Service
public class AddressService implements AddressServiceImp{
     @Autowired
    private AddressRepository addressRepository;

    public List<Address> findAll (HttpSession session){
        Object o=session.getAttribute("loginUserId");
        if (o instanceof Integer) {
            return  (List<Address>)addressRepository.findAll((Integer)o); 
        }
        else{
       return new ArrayList<Address>();
        }
        
    }

    public void deleteById (int id,HttpSession session){
    Object o=session.getAttribute("loginUserId");
        if (o instanceof Integer) {
            int a=addressRepository.findByUser((Integer)o);
                    addressRepository.deleteById(id);
            if (a==id) {
                List<Address> addresses=(List<Address>)addressRepository.findAll((Integer)o);
                System.out.println(addresses.size());
                if (addresses.size()>=1) {
                   detailed(addresses.get(0).getId(),session);
               }
            }
        
        }

    }

    public void update (Address address){
        addressRepository.update(address);
    }

    public void add (Address address,HttpSession session){
        Object o=session.getAttribute("loginUserId");
        if (o instanceof Integer) {
            if (addressRepository.findAll((Integer)o).size()==0) {
                address.setDefault_selection(true);
            }
            else{
            address.setDefault_selection(false);
            }  
         addressRepository.create(address,(Integer)o);
        }
       
    }

    public void detailed (int id,HttpSession session){
        Object o=session.getAttribute("loginUserId");
        if (o instanceof Integer) {
            if(addressRepository.findByUser((Integer)o)!=null){
            addressRepository.detailed0(addressRepository.findByUser((Integer)o));
            }
            addressRepository.detailed1(id);
        }
    }
}
