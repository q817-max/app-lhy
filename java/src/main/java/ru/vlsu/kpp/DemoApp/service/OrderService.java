package ru.vlsu.kpp.DemoApp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vlsu.kpp.DemoApp.service.Imp.*;
import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.*;
import ru.vlsu.kpp.DemoApp.repository.*;

@Service
public class OrderService implements OrderServiceImp{
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CommodityRepository commodityRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ComplaintRepository complaintRepository;

    public void deleteById(int id){
        complaintRepository.deleteByOrderId(id);
        orderRepository.deleteById(id);
    }

    public List<OrderCommodity> findAll (HttpSession session, String state){
        Object loginUserIdObj = session.getAttribute("loginUserId");
        int loginUserId = 0; 
        if (loginUserIdObj instanceof Integer) { 
            loginUserId = (Integer) loginUserIdObj;
            if (state.equals("All")) {
                return  (List<OrderCommodity>)orderRepository.findAll(loginUserId);
            }
            else{
                return (List<OrderCommodity>)orderRepository.findByState(loginUserId,state);
            }
        }
        else {
            return (List<OrderCommodity>)orderRepository.findByState(loginUserId,state);
    }
}

    public List<OrderCommodity> findByMerchant (HttpSession session, String state){
        Object loginObj = session.getAttribute("loginUserId");
        int merchantsId = 0;
        if (loginObj instanceof Integer) {
            merchantsId = (Integer) loginObj;
        }
        if (state.equals("All")) {
            return (List<OrderCommodity>)orderRepository.findByMerchant(merchantsId);
        } else {
            return (List<OrderCommodity>)orderRepository.findByMerchantAndState(merchantsId, state);
        }
    }

    // 买家确认收货 → 订单完成 + 商家收款
    public String confirmReceipt (HttpSession session, int orderId){
        Object loginObj = session.getAttribute("loginUserId");
        if (!(loginObj instanceof Integer)) {
            return "Please login";
        }
        int userId = (Integer) loginObj;

        OrderCommodity order = orderRepository.findById(orderId);
        if (order == null) {
            return "Order not found";
        }

        // 验证是买家本人
        if (order.getUser() == null || order.getUser().getId() != userId) {
            return "Unauthorized";
        }

        // 只能确认未完成订单
        if (!"Unfinished".equals(order.getState())) {
            return "Order is not in Unfinished state";
        }

        // 获取商品 → 获取卖家ID
        Commodity commodity = order.getCommodity();
        if (commodity == null) {
            return "Commodity not found";
        }
        int merchantId = commodityRepository.getMerchantsId(commodity.getId());

        // 计算订单总额
        int totalAmount = commodity.getPrice() * order.getQuantity();

        // 更新订单状态为已完成
        orderRepository.updateState(orderId, "Completed");

        // 卖家余额增加
        userRepository.recharge(merchantId, totalAmount);

        return "Receipt confirmed";
    }
}

