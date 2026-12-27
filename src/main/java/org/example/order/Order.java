package org.example.order;

import org.example.payment.PaymentMethod;
import org.example.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String orderId;
    private String customerName;

    private final List<OrderItem> items;
    private String paymentMethodName;
    private OrderStatus status;

    private double paymentFee;
    private double amountPaid;

    public Order(String orderId, String customerName) {
        if (orderId == null || orderId.isBlank()){
            throw new IllegalArgumentException("Invalid Id");
        }
        this.orderId = orderId;
        if (customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("Invalid name");
        }
        this.customerName = customerName;

        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.paymentFee = 0;
        this.amountPaid = 0;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
//        for (OrderItem item : items) {
//            System.out.println(item);
//        }
        return List.copyOf(items);

    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public OrderItem addItem(Product product, int quantity){
        if (status != OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status.name());
        }
        if (product == null || quantity < 1 || quantity > 50){
            throw new IllegalArgumentException("Error in addition");
        }
        for (OrderItem item : items){
            if (item.getProduct().getId().equalsIgnoreCase(product.getId())){
                item.increaseQuantity(quantity);
                return item;
            }
        }
        items.add(new OrderItem(product,quantity));
        return items.getLast();
    }

    public void removeItem(String productId){
        if (status != OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status.name());
        }
        if (items == null || items.isEmpty()){
            throw new IllegalArgumentException("Error no order items");
        }
        for (OrderItem item : items){
            if (item.getProduct().getId().equalsIgnoreCase(productId)){
                items.remove(item);
                return;
            }
        }
        throw new IllegalArgumentException("Product  "+ productId + " is not in order " + orderId);
    }

    public double calculateTotal(){
        if (items.isEmpty()){
            return 0.0;
        }
        double total = 0;
        for (OrderItem item : items){
            total += item.getTotal();
        }
        return total;
    }

    public boolean pay(PaymentMethod method){
        if (method == null){
            throw new IllegalArgumentException("method must not be null");
        }

        if (!helper(OrderStatus.PAID)){
            throw new IllegalStateException("it must be PENDING");
        }
        if (items.isEmpty()){
            throw new IllegalStateException("Cannot pay for an empty order.");
        }
        var total = calculateTotal();
        var fee = method.calculateFee(total);
        var change = method.pay(fee + total);
        if (change){
            paymentMethodName = method.getName();
            paymentFee = fee;
            amountPaid = total + fee;
            status = OrderStatus.PAID;
            return true;
        }else {
            return false;
        }
    }

    public void ship(){
        if (helper(OrderStatus.SHIPPED)){
            status = OrderStatus.SHIPPED;
        }else {
            throw new IllegalStateException("“Cannot move order " + orderId + " from " + status.name() + " to SHIPPED.");
        }
    }

    public void deliver(){
        if (helper(OrderStatus.DELIVERED)){
            status = OrderStatus.DELIVERED;
        }else {
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status.name() + " to DELIVERED.");
        }
    }

    public double cancel(){
        if (status == OrderStatus.PENDING){
            status = OrderStatus.CANCELLED;
            return 0.0;
        }
        if (status == OrderStatus.PAID){
            status = OrderStatus.CANCELLED;
            return calculateTotal();
        }
        throw new IllegalStateException("Cannot move order " + orderId + " from " + status.name() + " to CANCELLED.");
    }

    private boolean helper(OrderStatus next){
        //         throw new IllegalStateException("Cannot move order " + orderId + " from " + status.name() + " to " + next.name() + " .");
        return status.canMoveTo(next);
    }
}
