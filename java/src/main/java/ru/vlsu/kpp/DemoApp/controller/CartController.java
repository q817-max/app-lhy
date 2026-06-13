package ru.vlsu.kpp.DemoApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.CartCommodity;
import ru.vlsu.kpp.DemoApp.service.*;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("/delete")
   public void deleteById(int id){
    cartService.deleteById(id);
    }

    @GetMapping("/findAll")
    public List<CartCommodity> findAll (HttpSession session){
        return cartService.findAll(session);
    }

    @GetMapping("/add")
    public String buy (HttpSession session,@RequestParam int commodityId,@RequestParam int quantity){
        return cartService.buy(session, commodityId, quantity);
    }
}
