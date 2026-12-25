package org.example;


import org.example.order.Order;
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
                    var pId =  in.nextLine();
                    System.out.print("Enter quantity");
                    var quantity = readInt();
                    addProductToOrder(oId, pId, quantity);
                }
                case 4 -> {
                }
                case 5 -> {
                }
                case 6 -> {
                }
                case 7 -> {
                }
                case 8 -> {
                }
                case 9 -> {
                }
                case 10 -> {
                }
                case 0 -> {
                }
                default -> {
                    System.out.println("Error: Invalid option. Please choose a number from the menu.");
                }
            }
        } while (option == 0);

    }

    private void addProductToOrder(String orId, String pId, int quantity) {
        try {
            var p = store.findProduct(pId);
            var o = store.findOrder(orId).addItem(p,quantity);
            System.out.println(p.toString() + " addition quantity: " + quantity + " total quantity: " + o.getQuantity() + " total: " + o.getTotal());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    private void createNewOrder(String name) {
        try {
            Order order = store.createOrder(name);
            System.out.println(order.getOrderId() + " created for " + name + " . Status: " + order.getStatus());

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }

    private void viewProducts() {
        var list = store.getCatalog();
        for (Product p : list) {
            System.out.println("id: " + p.getId() + "name: " + p.getName() + "price: " + p.getBasePrice() + "price note: " + p.getPricingNote());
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
