package ru.vlsu.kpp.DemoApp.controller;
import java.lang.reflect.Parameter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.service.*;
import ru.vlsu.kpp.DemoApp.model.*;

@RestController
@RequestMapping("/merchants")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class MerchantsController {
   @Autowired
    private MerchantsService merchantsService; 
    @PostMapping("/login")
    public String login(@RequestParam String username,@RequestParam String password, HttpSession session) {
         return merchantsService.login(username, password, session);
    }
    @GetMapping("/find")
    public Merchants find(HttpSession session) {
        return merchantsService.find(session);
    }
    @GetMapping("/logout")
    public void logout (HttpSession session){
        merchantsService.logout(session);
    }
    @PostMapping("/create")
    public String save (@RequestBody Merchants merchants){
        return merchantsService.save(merchants);
    }
    @PostMapping("/update")
    public String update (@RequestBody Merchants merchants){
      return  merchantsService.update(merchants);
    }

}
