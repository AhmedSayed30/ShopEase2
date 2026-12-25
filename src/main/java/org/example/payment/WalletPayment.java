package org.example.payment;

public class WalletPayment implements PaymentMethod{
    private final String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {
        if (phoneNumber == null || !phoneNumber.matches("^01[0-9]{9}$")){
            throw new IllegalArgumentException("invalid number");
        }
        this.phoneNumber = phoneNumber;
        if (balance < 0) {
            throw new IllegalArgumentException("low balance");
        }
        this.balance = balance;
    }

    @Override
    public String getName() {
        return "Wallet " + phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0;
    }

    @Override
    public boolean pay(double amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        if (balance >= amount){
            balance -= amount;
            return true;
        }else {
            return false;
        }
    }
}
