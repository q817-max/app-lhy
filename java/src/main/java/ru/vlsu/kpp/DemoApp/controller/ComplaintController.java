package ru.vlsu.kpp.DemoApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.Complaint;
import ru.vlsu.kpp.DemoApp.service.ComplaintService;

@RestController
@RequestMapping("/complaint")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    // 买家创建申诉
    @PostMapping("/create")
    public String create(HttpSession session, @RequestParam int orderId, @RequestParam String reason) {
        return complaintService.create(session, orderId, reason);
    }

    // 管理员：获取所有申诉
    @GetMapping("/findAll")
    public List<Complaint> findAll() {
        return complaintService.findAll();
    }

    // 按订单ID查找申诉（前端判断订单是否被申诉）
    @GetMapping("/findByOrder")
    public Complaint findByOrderId(@RequestParam int orderId) {
        return complaintService.findByOrderId(orderId);
    }

    // 管理员：驳回申诉
    @PostMapping("/reject")
    public String reject(@RequestParam int id) {
        return complaintService.reject(id);
    }

    // 管理员：商家退款
    @PostMapping("/refund")
    public String refund(@RequestParam int id) {
        return complaintService.refund(id);
    }
}
