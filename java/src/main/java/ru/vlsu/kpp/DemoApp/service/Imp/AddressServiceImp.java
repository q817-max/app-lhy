package ru.vlsu.kpp.DemoApp.service.Imp;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.Address;

public interface AddressServiceImp {
    public List<Address> findAll (HttpSession session);

    public void deleteById (int id,HttpSession session);

    public void update (Address address);
}
