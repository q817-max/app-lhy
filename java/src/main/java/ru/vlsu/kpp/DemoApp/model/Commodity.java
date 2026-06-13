package ru.vlsu.kpp.DemoApp.model;

import java.util.List;


public class Commodity {

     private int id;
     private String name;
     private int price;
     private String image_url;
    @Override
    public String toString() {
        return "Commodity [id=" + id + ", name=" + name + ", price=" + price + ", image_url=" + image_url + "]";
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImge_url(String image_url) {
        this.image_url = image_url;
    }

    public Commodity(){}

    public Commodity(int id, String name, int price, String imgAddress, List<CartCommodity> cartCommodity,
            List<ru.vlsu.kpp.DemoApp.model.OrderCommodity> orderCommodity, Merchants merchants, List<Type> types, String image_url) {
                    this.id = id;
                    this.name = name;
                    this.price = price;
                    this.image_url = image_url;
        this.cartCommodity = cartCommodity;
        OrderCommodity = orderCommodity;
        this.merchants = merchants;
        this.types = types;
    }
    public int getId() {
        return id;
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

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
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

    public Merchants getMerchants() {
        return merchants;
    }

    public void setMerchants(Merchants merchants) {
        this.merchants = merchants;
    }

    public List<Type> getTypes() {
        return types;
    }

    public void setTypes(List<Type> types) {
        this.types = types;
    }

      List<CartCommodity> cartCommodity;

      List<Apply> applies;


      List<OrderCommodity> OrderCommodity;


     private Merchants merchants;


      List<Type> types;
}
