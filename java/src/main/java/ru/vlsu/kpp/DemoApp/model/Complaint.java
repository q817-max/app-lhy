package ru.vlsu.kpp.DemoApp.model;

public class Complaint {

    private int id;
    private int complainantId;  // 买家ID（投诉发起人）
    private int merchantId;     // 卖家ID（被投诉商家）
    private int orderId;        // 关联订单ID
    private String reason;      // 申诉原因
    private String state;       // Pending / Rejected / Refunded
    private String createdAt;   // 创建时间

    // 关联对象（展示用）
    private User complainant;
    private User merchant;
    private OrderCommodity order;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getComplainantId() {
        return complainantId;
    }
    public void setComplainantId(int complainantId) {
        this.complainantId = complainantId;
    }
    public int getMerchantId() {
        return merchantId;
    }
    public void setMerchantId(int merchantId) {
        this.merchantId = merchantId;
    }
    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }
    public User getComplainant() {
        return complainant;
    }
    public void setComplainant(User complainant) {
        this.complainant = complainant;
    }
    public User getMerchant() {
        return merchant;
    }
    public void setMerchant(User merchant) {
        this.merchant = merchant;
    }
    public OrderCommodity getOrder() {
        return order;
    }
    public void setOrder(OrderCommodity order) {
        this.order = order;
    }

    @Override
    public String toString() {
        return "Complaint [id=" + id + ", complainantId=" + complainantId + ", merchantId=" + merchantId
                + ", orderId=" + orderId + ", reason=" + reason + ", state=" + state + "]";
    }
}
