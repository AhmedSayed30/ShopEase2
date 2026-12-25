package org.example.product;

public class BulkProduct extends Product{
    private int bulkThreshold;
    private double discountPercent;

    public BulkProduct(String id, String name, double basePrice, int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
            if (bulkThreshold < 2 ){
                throw new IllegalArgumentException("invalid bulk threshold");
            }
            this.bulkThreshold = bulkThreshold;

            if (discountPercent <= 0 || discountPercent > 50){
                throw new IllegalArgumentException("invalid discount percent");
            }
            this.discountPercent = discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        super.checkQuantity(quantity);
        if (quantity < bulkThreshold){
            return getBasePrice() * quantity;
        }else {
            double total = getBasePrice() * quantity;
            double discount = total * discountPercent /100;
            return total - discount;
        }
    }

    @Override
    public String getPricingNote() {
        return discountPercent + "% off when buying " + bulkThreshold + " or more.";
    }
}
