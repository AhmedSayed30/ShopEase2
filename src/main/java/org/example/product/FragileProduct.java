package org.example.product;

public class FragileProduct extends Product{
    private double packagingFee;
    public FragileProduct(String id, String name, double basePrice, double packagingFee) {
        super(id, name, basePrice);
            if (packagingFee < 0){
                throw new IllegalArgumentException("invalid package fee");
            }
            this.packagingFee = packagingFee;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        checkQuantity(quantity);
        return (getBasePrice() + packagingFee) * quantity;
    }

    @Override
    public String getPricingNote() {
        return "+ " + packagingFee + " packaging fee per unit.";
    }
}
