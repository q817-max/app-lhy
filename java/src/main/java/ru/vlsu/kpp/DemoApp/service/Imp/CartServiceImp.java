package ru.vlsu.kpp.DemoApp.service.Imp;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.CartCommodity;

public interface CartServiceImp {
    public List<CartCommodity> findAll (HttpSession session);

    public String buy (HttpSession session,int commodityId,int quantity);

    public void deleteById(int id);
}
