package ru.vlsu.kpp.DemoApp.model;


public class Apply {
     private int id;
     private String name;
     private String image_url;
     private String state;
     private String type;
     private String application_results;
      private Commodity commodity;
      public String getApplication_results() {
        return application_results;
    }
      public void setApplication_results(String application_results) {
          this.application_results = application_results;
      }
      private Merchants merchants;


     @Override
    public String toString() {
        return "Apply [id=" + id + ", name=" + name + ", image_url=" + image_url + ", state=" + state + ", type=" + type
                + ", application_results=" + application_results + ", commodity=" + commodity + ", merchants="
                + merchants + ", price=" + price + "]";
    }
     private int price;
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
     public String getImage_url() {
         return image_url;
     }
     public void setImage_url(String image_url) {
         this.image_url = image_url;
     }
     public String getState() {
         return state;
     }
     public void setState(String state) {
         this.state = state;
     }
     public String getType() {
         return type;
     }
     public void setType(String type) {
         this.type = type;
     }
}
