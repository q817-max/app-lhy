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
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/logout")
    public void logout (HttpSession session){
        userService.logout(session);
    }

        @GetMapping("/adminLogout")
    public void adminLogout (HttpSession session){
        userService.adminLogout(session);
    }

    @GetMapping("/findAll")
    public List<User> findAll (){
        return  (List<User>)userService.findAll();
    }

    @GetMapping("/find")
    public User find(HttpSession session) {
        return userService.find(session);
    }

    @GetMapping("/findAdmin")
    public Admin findAdmin(HttpSession session) {
        return userService.findAdmin(session);
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session) {
        return userService.login(username, password, session);
    }

    @PostMapping("/adminLogin")
    public String adminLogin(@RequestParam String username, @RequestParam String password, HttpSession session) {
        return userService.adminLogin(username, password, session);
    }

    @GetMapping("/deleteById/{id}")
    public void deleteById (@PathVariable int id){
        userService.deleteById(id);
    }

    @PostMapping("/create")
    public String save (@RequestParam String name,@RequestParam String username,@RequestParam String password,@RequestParam String telephone){
        return userService.save(name, username, password, telephone);
    }

    @GetMapping("/recharge")
    void recharge(@RequestParam int id,@RequestParam int sum){
        userService.recharge(id, sum);
    }

    @PostMapping("/update")
    public String update (@RequestBody User user){
       return userService.update(user);
    }
        @PostMapping("/adminUpdate")
    public String adminUpdate (@RequestBody Admin admin){
       return userService.adminUpdate(admin);
    }

}
