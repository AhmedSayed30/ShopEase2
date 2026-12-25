package org.example.product;

public abstract class Product {
    private String id;
    private String name;
    private double basePrice;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public Product(String id, String name, double basePrice) {
            if (id == null || id.isBlank()){
                throw new IllegalArgumentException("invalid id");
            }
            this.id = id;
            if (name == null || name.isBlank()){
                throw new IllegalArgumentException("invalid name");
            }
            this.name = name;
            if (basePrice <= 0){
                throw new IllegalArgumentException("invalid price");
            }
            this.basePrice = basePrice;
    }

    public abstract double calculateItemTotal(int quantity);

    public abstract String getPricingNote();

    protected void checkQuantity(int quantity){
            if (quantity < 1){
                throw new IllegalArgumentException("quantity less than 1");
            }
    }
}
