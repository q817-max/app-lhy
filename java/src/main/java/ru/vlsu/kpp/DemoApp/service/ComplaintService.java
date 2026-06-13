package ru.vlsu.kpp.DemoApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.*;
import ru.vlsu.kpp.DemoApp.repository.*;
import ru.vlsu.kpp.DemoApp.service.Imp.ComplaintServiceImp;

@Service
public class ComplaintService implements ComplaintServiceImp {

    @Autowired
    private ComplaintRepository complaintRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CommodityRepository commodityRepository;
    @Autowired
    private UserRepository userRepository;

    // 买家创建申诉
    public String create(HttpSession session, int orderId, String reason) {
        Object loginObj = session.getAttribute("loginUserId");
        if (!(loginObj instanceof Integer)) {
            return "Please login";
        }
        int complainantId = (Integer) loginObj;

        // 检查是否已经申诉过
        Complaint existing = complaintRepository.findByOrderId(orderId);
        if (existing != null) {
            return "Already appealed";
        }

        // 获取订单信息
        OrderCommodity order = orderRepository.findById(orderId);
        if (order == null) {
            return "Order not found";
        }

        // 获取商品 → 获取卖家ID
        Commodity commodity = order.getCommodity();
        if (commodity == null) {
            return "Commodity not found";
        }
        int merchantId = commodityRepository.getMerchantsId(commodity.getId());

        // 创建投诉
        Complaint complaint = new Complaint();
        complaint.setComplainantId(complainantId);
        complaint.setMerchantId(merchantId);
        complaint.setOrderId(orderId);
        complaint.setReason(reason);
        complaintRepository.create(complaint);

        return "Appeal submitted successfully";
    }

    // 管理员：获取所有申诉
    public List<Complaint> findAll() {
        return complaintRepository.findAll();
    }

    // 按订单ID查找
    public Complaint findByOrderId(int orderId) {
        return complaintRepository.findByOrderId(orderId);
    }

    // 管理员：驳回申诉
    public String reject(int id) {
        Complaint complaint = complaintRepository.findById(id);
        if (complaint == null) {
            return "Complaint not found";
        }
        complaintRepository.updateState(id, "Rejected");
        return "Appeal rejected";
    }

    // 管理员：商家退款
    public String refund(int id) {
        Complaint complaint = complaintRepository.findById(id);
        if (complaint == null) {
            return "Complaint not found";
        }

        // 获取订单信息
        OrderCommodity order = orderRepository.findById(complaint.getOrderId());
        if (order == null) {
            return "Order not found";
        }

        int quantity = order.getQuantity();
        Commodity commodity = order.getCommodity();
        if (commodity == null) {
            return "Commodity not found";
        }
        int price = commodity.getPrice();
        int totalAmount = price * quantity;

        int merchantId = complaint.getMerchantId();
        int complainantId = complaint.getComplainantId();

        // 商家余额减少
        userRepository.deductBalance(merchantId, totalAmount);
        // 买家余额增加
        userRepository.recharge(complainantId, totalAmount);

        complaintRepository.updateState(id, "Refunded");

        return "Refund successful";
    }
}
