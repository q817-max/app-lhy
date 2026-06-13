package ru.vlsu.kpp.DemoApp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.*;
import ru.vlsu.kpp.DemoApp.service.*;

@RestController
@RequestMapping("/order")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {
    @Autowired
    private OrderService orderService;
    
    @GetMapping("/delete")
   public void deleteById(int id){
        orderService.deleteById(id);
    }

    @GetMapping("/findAll")
    public List<OrderCommodity> findAll (HttpSession session, String state){
    return orderService.findAll(session, state);
}

    @GetMapping("/findByMerchant")
    public List<OrderCommodity> findByMerchant(HttpSession session, String state){
        return orderService.findByMerchant(session, state);
    }

    @PostMapping("/confirmReceipt")
    public String confirmReceipt(HttpSession session, @RequestParam int id){
        return orderService.confirmReceipt(session, id);
    }
}
