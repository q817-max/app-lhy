package ru.vlsu.kpp.DemoApp.model;

import java.util.List;

public class Merchants {

     private int id;
     private String name;  
     private String username;
     private String password;
     
     public int getId() {
        return id;
    }

     @Override
    public String toString() {
        return "Merchants [id=" + id + ", name=" + name + ", username=" + username + ", password=" + password
                + ", commoditys=" + commoditys + "]";
    }

     public void setId(int id) {
         this.id = id;
     }

     public String getName() {
         return name;
     }

     public void setName(String name) {
         this.name = name;
     }

     public String getUsername() {
         return username;
     }

     public void setUsername(String username) {
         this.username = username;
     }

     public String getPassword() {
         return password;
     }

     public void setPassword(String password) {
         this.password = password;
     }


      List<Commodity> commoditys;

      List<Apply> applies;
}
