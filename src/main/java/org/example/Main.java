package org.example;


import org.example.order.Order;
import org.example.order.OrderItem;
import org.example.order.OrderStatus;
import org.example.payment.CardPayment;
import org.example.payment.CashOnDelivery;
import org.example.payment.PaymentMethod;
import org.example.payment.WalletPayment;
import org.example.product.Product;

import java.util.Scanner;

public class Main {
    Scanner in = new Scanner(System.in);
    Store store = new Store();

    void main() {

        int option = -1;
        do {
            showMenu();
            option = readInt();

            switch (option) {
                case 1 -> {
                    viewProducts();
                }
                case 2 -> {
                    System.out.print("Enter Customer name: ");
                    String name = in.nextLine();
                    createNewOrder(name);
                }
                case 3 -> {
                    System.out.print("Enter order id: ");
                    var oId = in.nextLine();
                    System.out.print("Enter product id: ");
                    var pId = in.nextLine();
                    System.out.print("Enter quantity: ");
                    var quantity = readInt();
                    addProductToOrder(oId, pId, quantity);
                }
                case 4 -> {
                    System.out.print("Enter order id: ");
                    var oId = in.nextLine();
                    System.out.print("Enter product id: ");
                    var pId = in.nextLine();
                    removeProductFromOrder(oId, pId);
                }
                case 5 -> {
                    System.out.print("Enter order id: ");
                    var oId = in.nextLine();
                    viewOrderDetails(oId);
                }
                case 6 -> {
                    System.out.print("Enter order id: ");
                    var oId = in.nextLine();
                    System.out.println("Payment method:- \n" +
                            "1. Cash onDelivery\n" +
                            "2. Card\n" +
                            "3. Wallet\n");
                    System.out.print("Choose method: ");
                    var method = chooseMethod();
                    payForOrder(oId, method);
                }
                case 7 -> {
                    System.out.print("Enter order id: ");
                    var oId = in.nextLine();
                    shipOrder(oId);
                }
                case 8 -> {
                    System.out.print("Enter order id: ");
                    var oId = in.nextLine();
                    markOrderAsDelivered(oId);
                }
                case 9 -> {
                    System.out.print("Enter order id: ");
                    var oId = in.nextLine();
                    cancelOrder(oId);
                }
                case 10 -> {
                    viewAllOrders();
                }
                case 0 -> {
                    System.out.println("Goodbye!");
                    break;
                }
                default -> {
                    System.out.println("Error: Invalid option. Please choose a number from the menu.");
                }
            }
        } while (option != 0);

    }

    private void viewAllOrders() {
        try {
            for (Order o : store.getOrders()) {
                System.out.println("id: " + o.getOrderId() + " customer name: " + o.getCustomerName() + " number of lines: " + o.getItems().size() + " total: "
                        + String.format("%.2f", o.calculateTotal()) + " status: " + o.getStatus().getLabel());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void cancelOrder(String oId) {
        try {
            var o = store.findOrder(oId);
            var refund = o.cancel();
            if (refund > 0) {
                System.out.println(refund + " fee not return: " + String.format("%.2f", o.getPaymentFee()));
            } else {
                System.out.println("no refund");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void markOrderAsDelivered(String oId) {
        try {
            var o = store.findOrder(oId);
            o.deliver();
            System.out.println("Order " + oId + " is now DELIVERED.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void shipOrder(String oId) {
        try {
            var o = store.findOrder(oId);
            o.ship();
            System.out.println("Order " + oId + " is now SHIPPED.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    private void payForOrder(String oId, PaymentMethod method) {
        try {
            var o = store.findOrder(oId);
            System.out.println("Total: " + String.format("%.2f", o.calculateTotal()));
            if (o.pay(method)) {
                System.out.println("Method Name: " + o.getPaymentMethodName() + "   Total: " + String.format("%.2f", o.calculateTotal()) + "   Fee: " + String.format("%.2f", o.getPaymentFee()) +
                        "   Total amount: " + String.format("%.2f", o.getAmountPaid()) +
                        "   Status: " + o.getStatus().name());
            } else {
                System.out.println("Payment declined by " + method.getName() + " . Order " + o.getOrderId() + "is still " + o.getStatus().name());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    private PaymentMethod chooseMethod() {
        var choose = -1;
        do {
            choose = readInt();
            switch (choose) {
                case 1 -> {
                    return new CashOnDelivery();
                }
                case 2 -> {
                    try {
                        System.out.print("Enter card holder name: ");
                        var holderName = in.nextLine();
                        System.out.print("Enter card name: ");
                        var cardNumber = in.nextLine();
                        System.out.print("Enter available limit: ");
                        var limit = in.nextDouble();
                        in.nextLine();
                        return new CardPayment(holderName, cardNumber, limit);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

                }
                case 3 -> {
                    try {
                        System.out.print("Enter phone number: ");
                        var phoneNumber = in.nextLine();
                        System.out.print("Enter balance: ");
                        var balance = in.nextDouble();
                        in.nextLine();
                        return new WalletPayment(phoneNumber, balance);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
                default -> {
                    System.out.println("invalid payment method");
                }
            }
        } while (choose != 0);
        return null;
    }

    private void viewOrderDetails(String oId) {
        try {
            var o = store.findOrder(oId);
            System.out.println(o.getOrderId() + "   customer name: " + o.getCustomerName() + "  status" + o.getStatus().getLabel() + " .");
            if (o.getItems().isEmpty()){
                System.out.println("no items yet");
                return;
            }
            for (OrderItem item : o.getItems()) {
                System.out.println(item.getProduct().getName() + "  " + item.getQuantity() + "  " + item.getTotal());
            }
            System.out.printf("%.2f%n", o.calculateTotal());
            if (o.getStatus() == OrderStatus.PAID) {
                System.out.println("Payment method name: " + o.getPaymentMethodName() + " fee: " + String.format("%.2f", o.getPaymentFee()) + " amount charged: " + String.format("%.2f", o.getAmountPaid()));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeProductFromOrder(String oId, String pId) {
        try {
            var p = store.findProduct(pId);
            var o = store.findOrder(oId);
            o.removeItem(pId);
            System.out.println("Remove " + "product id: " + p.getId() + ", product name: " + p.getName()  + " from " + oId + " new total: " + String.format("%.2f", o.calculateTotal()));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void addProductToOrder(String orId, String pId, int quantity) {
        try {
            var p = store.findProduct(pId);
            var o = store.findOrder(orId).addItem(p, quantity);
            System.out.println("Product id: " + p.getId() + "   Product name: " + p.getName() + "   Product price: " + p.getBasePrice() +
                    "   product note: " + p.getPricingNote() + "    addition quantity: " + quantity +
                    "   total quantity: " + o.getQuantity() +
                    "   total: " + o.getTotal());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    private void createNewOrder(String name) {
        try {
            Order order = store.createOrder(name);
            System.out.println(order.getOrderId() + " created for " + name + " . Status: " + order.getStatus());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    private void viewProducts() {
        var list = store.getCatalog();
        for (Product p : list) {
            System.out.println("id: " + p.getId() + "   name: " + p.getName() + "   price: " + p.getBasePrice() +
                    "   price note: " + p.getPricingNote());
        }
    }

    private void showMenu() {
        System.out.print("===== ShopEase Order Manager =====\n" +
                "1. View products\n" +
                "2. Create new order\n" +
                "3. Add product to order\n" +
                "4. Remove product from order\n" +
                "5. View order details\n" +
                "6. Pay for order\n" +
                "7. Ship order\n" +
                "8. Mark order as delivered\n" +
                "9. Cancel order\n" +
                "10. View all orders\n" +
                "0. Exit\n" +
                "Choose an option: ");
    }

    private int readInt() {
        while (true) {
            String input = in.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
