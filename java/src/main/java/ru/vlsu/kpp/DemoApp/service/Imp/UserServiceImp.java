package ru.vlsu.kpp.DemoApp.service.Imp;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.User;
import ru.vlsu.kpp.DemoApp.model.Admin;
public interface UserServiceImp {
    public List<User> findAll ();

    public User find(HttpSession session);


    public String login(String username, String password, HttpSession session);


    public void deleteById (int id);

    public void logout (HttpSession session);


    public String save (String name,String username,String password,String telephone);
 
    public void recharge(int id,int sum);

    public String update (User user);

    public String adminUpdate(Admin admin);
}
