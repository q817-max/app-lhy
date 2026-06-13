package ru.vlsu.kpp.DemoApp.controller;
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
@RequestMapping("/address")
@CrossOrigin(origins = "http://localhost:3000")
public class AddressController {
    @Autowired
    private AddressService addressService;

    @GetMapping("/findAll")
    public List<Address> findAll (HttpSession session){
        return  (List<Address>)addressService.findAll(session);
    }

    @GetMapping("/deleteById/{id}")
    public void deleteById (@PathVariable int id,HttpSession session){
        addressService.deleteById(id,session);
    }

    @PostMapping("/update")
    public void update (@RequestBody Address address){
        addressService.update(address);
    }
    @PostMapping("/add")
    public void add (@RequestBody Address address,HttpSession session){
        addressService.add(address,session);
    }
    @GetMapping("/detailed")
    public void detailed (@RequestParam int id,HttpSession session){
        addressService.detailed(id,session);
    }
}
