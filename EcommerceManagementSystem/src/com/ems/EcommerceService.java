
package com.ems;

import java.util.ArrayList;
import java.util.HashMap;

public class EcommerceService {

    private ArrayList<Product> products;
    private ArrayList<Customer> customers;
    private ArrayList<Order> orders;
    private HashMap<Integer, Cart> carts;

    private int orderCounter = 1001;

    public EcommerceService() {

        products = new ArrayList<>();
        customers = new ArrayList<>();
        orders = new ArrayList<>();
        carts = new HashMap<>();
    }

    // Add Product
    public void addProduct(Product product) {

        if (searchProduct(product.getProduct_id()) == null) {

            products.add(product);
            System.out.println("Product added successfully!");

        } else {
            System.out.println("Product already exists!");
        }
    }

    // View Products
    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Search Product
    public Product searchProduct(int product_id) {

        for (Product p : products) {

            if (p.getProduct_id() == product_id) {
                return p;
            }
        }

        return null;
    }

    // Update Product
    public void updateProduct(int product_id, double price, int quantity) {

        Product p = searchProduct(product_id);

        if (p != null) {

            p.setPrice(price);
            p.setQuantity(quantity);

            System.out.println("Product updated successfully!");

        } else {
            System.out.println("Product not found!");
        }
    }

    // Delete Product
    public void deleteProduct(int product_id) {

        Product p = searchProduct(product_id);

        if (p != null) {

            products.remove(p);

            for (Cart cart : carts.values()) {
                cart.removeProductSilently(product_id);
            }

            System.out.println("Product removed successfully!");

        } else {
            System.out.println("Product not found!");
        }
    }

    // Register Customer
    public boolean createCustomer(Customer customer) {

        if (searchCustomer(customer.getCustomer_id()) != null) {

            System.out.println("Customer already exists!");
            return false;
        }

        customers.add(customer);

        carts.put(customer.getCustomer_id(), new Cart());

        System.out.println("Customer registered successfully!");

        return true;
    }

    // Search Customer
    public Customer searchCustomer(int customer_id) {

        for (Customer c : customers) {

            if (c.getCustomer_id() == customer_id) {
                return c;
            }
        }

        return null;
    }

    // Add Product to Cart
    public void addToCart(int customer_id, int product_id, int quantity)
            throws InvalidProductException {

        Customer customer = searchCustomer(customer_id);

        if (customer == null) {
            throw new InvalidProductException("Customer not found!");
        }

        Product product = searchProduct(product_id);

        if (product == null) {
            throw new InvalidProductException("Product not found!");
        }

        if (quantity <= 0) {
            throw new InvalidProductException("Invalid quantity!");
        }

        Cart cart = carts.get(customer_id);

        int oldQuantity = 0;

        for (int i = 0; i < cart.getProducts().size(); i++) {

            if (cart.getProducts().get(i).getProduct_id() == product_id) {

                oldQuantity = cart.getQuantities().get(i);
                break;
            }
        }

        if (oldQuantity + quantity > product.getQuantity()) {

            throw new InvalidProductException("Insufficient stock!");
        }

        cart.addProduct(product, quantity);

        System.out.println("Product added to cart!");
    }

    // View Cart
    public void viewCart(int customer_id) {

        Cart cart = carts.get(customer_id);

        if (cart != null) {
            cart.displayCart();
        } else {
            System.out.println("Cart not found!");
        }
    }

    // Remove Product from Cart
    public void removeFromCart(int customer_id, int product_id) {

        Cart cart = carts.get(customer_id);

        if (cart != null) {
            cart.removeProduct(product_id);
        } else {
            System.out.println("Cart not found!");
        }
    }

    // Place Order
    public void placeOrder(int customer_id)
            throws InvalidProductException {

        Customer customer = searchCustomer(customer_id);

        if (customer == null) {
            throw new InvalidProductException("Customer not found!");
        }

        Cart cart = carts.get(customer_id);

        if (cart == null || cart.isEmpty()) {
            throw new InvalidProductException("Cart is empty!");
        }

        double total = cart.calculateTotal();

        // Check Stock
        for (int i = 0; i < cart.getProducts().size(); i++) {

            Product p = cart.getProducts().get(i);

            int quantity = cart.getQuantities().get(i);

            if (quantity > p.getQuantity()) {

                throw new InvalidProductException(
                        "Insufficient stock for " + p.getName()
                );
            }
        }

        // Reduce Stock
        for (int i = 0; i < cart.getProducts().size(); i++) {

            Product p = cart.getProducts().get(i);

            int quantity = cart.getQuantities().get(i);

            p.setQuantity(p.getQuantity() - quantity);
        }

        // Create Order
        Order order = new Order(
                orderCounter,
                customer,
                total,
                "Placed"
        );

        orderCounter++;

        orders.add(order);

        System.out.println("\n===== ORDER CONFIRMED =====");
        System.out.println(order);

        cart.clearCart();
    }

    // View Orders
    public void viewOrders() {

        if (orders.isEmpty()) {
            System.out.println("No orders available!");
            return;
        }

        for (Order o : orders) {
            System.out.println(o);
        }
    }
}
