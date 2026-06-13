package ru.vlsu.kpp.DemoApp.model;


public class CartCommodity {

     private int id;
     private int quantity;
     
     private User user;

     public int getId() {
        return id;
    }

     public void setId(int id) {
         this.id = id;
     }

     public int getQuantity() {
         return quantity;
     }

     public void setQuantity(int quantity) {
         this.quantity = quantity;
     }

     public User getUser() {
         return user;
     }

     public void setUser(User user) {
         this.user = user;
     }

     public Commodity getCommodity() {
         return commodity;
     }

     public void setCommodity(Commodity commodity) {
         this.commodity = commodity;
     }
     private Commodity commodity;
}
