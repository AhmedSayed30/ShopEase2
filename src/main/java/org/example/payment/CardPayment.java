package org.example.payment;

public class CardPayment implements PaymentMethod{
    private final String cardHolderName;
    private final String cardNumber;
    private double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if (cardHolderName == null || cardHolderName.isBlank()){
            throw new IllegalArgumentException("invalid card hold name");
        }
        if (cardNumber == null || !cardNumber.matches("^[0-9]{16}$")){
            throw new IllegalArgumentException("invalid card number");
        }
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        if (availableLimit < 1){
            throw new IllegalArgumentException("low limit");
        }
        this.availableLimit = availableLimit;
    }

    @Override
    public String getName() {
        return "Card ending " + cardNumber.substring(cardHolderName.length() - 4);
    }

    @Override
    public double calculateFee(double orderTotal) {
        return orderTotal * (2.0/100);
    }

    @Override
    public boolean pay(double amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");

        if (availableLimit >= amount){
            availableLimit -= amount;
            return true;
        }else {
            return false;
        }
    }
}
