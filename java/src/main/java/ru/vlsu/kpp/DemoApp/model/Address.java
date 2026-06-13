package ru.vlsu.kpp.DemoApp.model;
import java.util.List;


public class Address {

      int id;
      String name;
      private String telephone;
      private String detailed_address;
      private boolean Default_selection;

      public String getName() {
        return name;
      }
      @Override
      public String toString() {
        return "Address [id=" + id + ", name=" + name + ", telephone=" + telephone + ", detailed_address="
            + detailed_address + ", Default_selection=" + Default_selection + ", user=" + user + ", orderCommoditys="
            + orderCommoditys + "]";
      }
      public String getDetailed_address() {
        return detailed_address;
      }
      public void setDetailed_address(String detailed_address) {
        this.detailed_address = detailed_address;
      }
      public boolean isDefault_selection() {
        return Default_selection;
      }
      public void setDefault_selection(boolean default_selection) {
        Default_selection = default_selection;
      }
      public void setName(String name) {
        this.name = name;
      }
      private User user;

      private List<OrderCommodity> orderCommoditys;

      public int getId() {
        return id;
      }
      public void setId(int id) {
        this.id = id;
      }
      public Address() {
      }
      public String getTelephone() {
        return telephone;
      }
      public void setTelephone(String telephone) {
        this.telephone = telephone;
      }

      public User getUser() {
        return user;
      }
      public void setUser(User user) {
        this.user = user;
      }
}
