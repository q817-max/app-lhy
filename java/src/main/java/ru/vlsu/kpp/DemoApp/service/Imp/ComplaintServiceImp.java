package ru.vlsu.kpp.DemoApp.service.Imp;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.Complaint;

public interface ComplaintServiceImp {
    public String create(HttpSession session, int orderId, String reason);
    public List<Complaint> findAll();
    public Complaint findByOrderId(int orderId);
    public String reject(int id);
    public String refund(int id);
}
