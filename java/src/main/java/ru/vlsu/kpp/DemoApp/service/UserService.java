package ru.vlsu.kpp.DemoApp.service;

import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vlsu.kpp.DemoApp.service.Imp.*;
import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.repository.*;
import ru.vlsu.kpp.DemoApp.model.*;
import ru.vlsu.kpp.DemoApp.util.*;

@Service
public class UserService implements UserServiceImp{
    @Autowired
    private UserRepository userRepository;
    
    private JwtUtil jwtUtil=new JwtUtil();
    public List<User> findAll (){
        return  userRepository.findAll();
    }

    public User find(HttpSession session) {
        User user = new User();
        Object loginUserIdObj = session.getAttribute("loginUserId");
        int loginUserId = 0; 
        if (loginUserIdObj instanceof Integer) { 
            loginUserId = (Integer) loginUserIdObj; 
             user = userRepository.findById(loginUserId);
        }
        return user;
    }
    public Admin findAdmin(HttpSession session) {
        Admin admin = new Admin();
        Object loginUserIdObj = session.getAttribute("adminId");
        int loginUserId = 0; 
        if (loginUserIdObj instanceof Integer) { 
            loginUserId = (Integer) loginUserIdObj; 
             admin = userRepository.findByIdAdmin(loginUserId);
        }
        return admin;
    }

// 修改 login 方法
public String login(String username, String password, HttpSession session) {
    User user = userRepository.find(username, password);
    if (user != null) {
        session.setAttribute("loginUserId", user.getId());
        // 新的token格式：USER_ID_{id}
        String token = jwtUtil.generateToken("USER_ID_" + user.getId());
        return token;
    }
    return null;
}

// 修改 adminLogin 方法  
public String adminLogin(String username, String password, HttpSession session) {
    Admin admin = userRepository.adminLogin(username, password);
    if (admin != null) {
        session.setAttribute("adminId", admin.getId());
        // 新的token格式：ADMIN_ID_{id}
        String token = jwtUtil.generateToken("ADMIN_ID_" + admin.getId());
        return token;
    }
    return null;
}



    public void deleteById (int id){
        userRepository.deleteById(id);
    }

    public void logout (HttpSession session){
        session.removeAttribute("loginUserId");
    }

        public void adminLogout (HttpSession session){
        session.removeAttribute("adminId");
    }


    public String save (String name,String username,String password,String telephone){
        List<User> users=userRepository.findAll();
        for(User user :users){
            if (user.getUsername().equals(username)) {
                return  "false"; 
            }
        }
        userRepository.create(name, username, password, telephone);
        return "true";
    }
 
    public void recharge(int id,int sum){
        userRepository.recharge(id, sum);
    }

public String update(User user) {
    // 获取所有用户
    List<User> users = userRepository.findAll();
    
    // 判断更新后的用户名是否已被其他用户使用
    for (User u : users) {
        if (u.getUsername().equals(user.getUsername()) && u.getId() != user.getId()) {
            return "false"; // 用户名重复，返回 false
        }
    }

    // 更新用户信息
    userRepository.update(user);
    return "true"; // 更新成功
}

public String adminUpdate(Admin admin) {
    // 获取所有管理员
    List<Admin> admins = userRepository.findAllAdmin();
    // 判断更新后的用户名是否已被其他管理员使用
    for (Admin a : admins) {
        if (a.getUsername().equals(admin.getUsername()) && a.getId() != admin.getId()) {
            return "false"; // 用户名重复，返回 false
        }
    }

    // 更新管理员信息
    userRepository.adminUpdate(admin);
    return "true"; // 更新成功
}
}
