
package com.ems;

import java.util.ArrayList;

public class Cart {

    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();

    // Add Product
    public void addProduct(Product product, int quantity) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getProduct_id() == product.getProduct_id()) {

                int oldQuantity = quantities.get(i);
                quantities.set(i, oldQuantity + quantity);

                return;
            }
        }

        products.add(product);
        quantities.add(quantity);
    }

    // Remove Product
    public void removeProduct(int product_id) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getProduct_id() == product_id) {

                products.remove(i);
                quantities.remove(i);

                System.out.println("Product removed from cart!");
                return;
            }
        }

        System.out.println("Product not found in cart!");
    }

    // Display Cart
    public void displayCart() {

        if (products.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n===== SHOPPING CART =====");

        for (int i = 0; i < products.size(); i++) {

            Product p = products.get(i);

            System.out.println("Product Name: " + p.getName());
            System.out.println("Price: " + p.getPrice());
            System.out.println("Quantity: " + quantities.get(i));

            System.out.println("Subtotal: "
                    + p.getPrice() * quantities.get(i));

            System.out.println("-----------------------");
        }

        System.out.println("Total Amount: " + calculateTotal());
    }

    // Calculate Total
    public double calculateTotal() {

        double total = 0;

        for (int i = 0; i < products.size(); i++) {

            total += products.get(i).getPrice() * quantities.get(i);
        }

        return total;
    }

    // Check Cart
    public boolean isEmpty() {
        return products.isEmpty();
    }

    // Get Products
    public ArrayList<Product> getProducts() {
        return products;
    }

    // Get Quantities
    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    // Clear Cart
    public void clearCart() {
        products.clear();
        quantities.clear();
    }

    // Remove Product Without Message
    public void removeProductSilently(int product_id) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getProduct_id() == product_id) {

                products.remove(i);
                quantities.remove(i);
                return;
            }
        }
    }
}
