package org.example.order;

import org.example.product.Product;

public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null){
            throw new IllegalArgumentException("product is null");
        }
        this.product = product;
        if (quantity < 1 || quantity > 50){
            throw new IllegalArgumentException("quantity out of range");
        }
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public Product getProduct() {
        return product;
    }

    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }

    public void increaseQuantity(int extra){
        if(extra < 1){
            throw new IllegalArgumentException("invalid extra");
        }
        if (extra + quantity > 50){
            throw new IllegalArgumentException("out of range");
        }
        quantity = quantity + extra;
    }
}
