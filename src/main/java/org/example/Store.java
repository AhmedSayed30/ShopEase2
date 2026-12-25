package org.example;

import org.example.order.Order;
import org.example.product.BulkProduct;
import org.example.product.FragileProduct;
import org.example.product.Product;
import org.example.product.RegularProduct;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<Product> catalog;
    private List<Order> orders;
    private int nextOrderNumber;

    public Store() {
        this.catalog = new ArrayList<>();
        catalog.add(new RegularProduct("P1","Wireless Mouse",350.00));
        catalog.add(new BulkProduct("P2","USB-C Cable",120.00,5,.1));
        catalog.add(new FragileProduct("P3","Glass Vase",480.00,30.00));
        catalog.add(new BulkProduct("P4","Notebook A5",45.00,10,.15));
        catalog.add(new RegularProduct("P5","Desk Lamp",900.00));
        catalog.add(new FragileProduct("P6","Ceramic Mug Set",260.00,20.00));
        this.orders = new ArrayList<>();
        this.nextOrderNumber = 1001;
    }

    public List<Product> getCatalog() {
        return catalog;
    }

    public Product findProduct(String productId){
        for (Product product : catalog){
            if (product.getId().equalsIgnoreCase(productId)){
                return product;
            }
        }
        throw new IllegalArgumentException("Product not found: " + productId);
    }

    public Order createOrder(String customerName){
        if (customerName.isBlank()){
            throw new IllegalArgumentException("Invalid customer name");
        }
        Order order = new Order("OPR-" + nextOrderNumber, customerName);
        orders.add(order);
        nextOrderNumber++;
        return order;
    }

    public Order findOrder(String orderId){
        for (Order order : orders){
            if (order.getOrderId().equalsIgnoreCase(orderId)){
                return order;
            }
        }
        throw new IllegalArgumentException("Order not found: " + orderId);
    }

    public List<Order> getOrders() {
        return orders;
    }
}
