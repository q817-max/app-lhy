package ru.vlsu.kpp.DemoApp.service.Imp;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.Merchants;

public interface MerchantsServiceImp {

    public Merchants find(HttpSession session);

    public String save (Merchants merchants);

    public String update (Merchants merchants);
}
