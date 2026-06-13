package ru.vlsu.kpp.DemoApp.model;


import java.util.List;




public class User {

      int id;
      private String name;
      private String username;
      private String password;
      private String telephone;
      private int balance;


      List<CartCommodity> cartCommodity;


      List<OrderCommodity> OrderCommodity;

      List<Address> addresses;


    public int getId() {
        return id;
      }
      public String getTelephone() {
      return telephone;
    }
    public void setTelephone(String telephone) {
      this.telephone = telephone;
    }
      @Override
    public String toString() {
      return "User [id=" + id + ", name=" + name + ", username=" + username + ", password=" + password + ", telephone="
          + telephone + ", balance=" + balance + "]";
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
    
      public int getBalance() {
        return balance;
      }
      public List<CartCommodity> getCartCommodity() {
        return cartCommodity;
      }
      public void setCartCommodity(List<CartCommodity> cartCommodity) {
        this.cartCommodity = cartCommodity;
      }
      public List<OrderCommodity> getOrderCommodity() {
        return OrderCommodity;
      }
      public void setOrderCommodity(List<OrderCommodity> orderCommodity) {
        OrderCommodity = orderCommodity;
      }
      public void setBalance(int balance) {
        this.balance = balance;
      }
      public List<Address> getAddresses() {
        return addresses;
      }
      public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
      }
}
