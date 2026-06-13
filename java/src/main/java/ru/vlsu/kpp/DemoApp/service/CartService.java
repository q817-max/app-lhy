package ru.vlsu.kpp.DemoApp.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vlsu.kpp.DemoApp.service.Imp.*;
import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.repository.*;
import ru.vlsu.kpp.DemoApp.model.*;
@Service
public class CartService implements CartServiceImp{
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private UserRepository userRepository;
  
    public List<CartCommodity> findAll (HttpSession session){
        Object loginUserIdObj = session.getAttribute("loginUserId");
        int loginUserId = 0; 
        if (loginUserIdObj instanceof Integer) { 
            loginUserId = (Integer) loginUserIdObj;
            System.out.println(cartRepository.findAll(loginUserId));
                return  cartRepository.findAll(loginUserId);
        }
        else{
            return new ArrayList<CartCommodity>();
        }

    }


    public String buy (HttpSession session,int commodityId,int quantity){
        String str=null;
        Object loginUserIdObj = session.getAttribute("loginUserId");
        int loginUserId = 0; 
        if (loginUserIdObj instanceof Integer) { 
            loginUserId = (Integer) loginUserIdObj;
                if(cartRepository.findCommodity(commodityId)==0)
                {
                    User user = userRepository.findById(loginUserId);
                    cartRepository.create(commodityId,quantity,user.getId());
                }
                else{
                    cartRepository.add(commodityId, quantity);
                }
                str="The product has been successfully added to the shopping cart";
        }
        else{
             str="Please login";
        }
        return str;
    }

    public void deleteById(int id){
        cartRepository.deleteById(id);
    }

}
