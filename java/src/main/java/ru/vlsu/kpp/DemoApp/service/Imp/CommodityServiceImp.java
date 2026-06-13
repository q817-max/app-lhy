package ru.vlsu.kpp.DemoApp.service.Imp;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.Commodity;

public interface CommodityServiceImp {
    public List<Commodity> findAll ();

    public List<Commodity> findByM(HttpSession session);

    public Commodity find(int id);

    public String buy (HttpSession session,int commodityId,int price,int quantity);

    public List<Commodity> search (String name);


    public void deleteById (int id);

    public void save (Commodity commodity,HttpSession session);
 
    public void update (Commodity commodity);

    public String identity (HttpSession session);

    public String findIdentity (HttpSession session);
}
