package ru.vlsu.kpp.DemoApp.model;




public class OrderCommodity {

    private int id;
    private int quantity;
    private String state;

    private User user;


    private Commodity commodity;

    private Address address;

    // 修正后的 toString 方法，避免空指针异常


    @Override
    public String toString() {
        return "OrderCommodity [id=" + id + ", quantity=" + quantity + ", state=" + state + ", user=" + user
                + ", commodity=" + commodity + ", address=" + address + "]";
    }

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

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Commodity getCommodity() {
        return commodity;
    }

    public void setCommodity(Commodity commodity) {
        this.commodity = commodity;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}