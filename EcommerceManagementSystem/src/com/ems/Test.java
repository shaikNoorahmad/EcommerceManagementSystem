
package com.ems;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EcommerceService service = new EcommerceService();

        while (true) {

            System.out.println("\n================================");
            System.out.println(" E-COMMERCE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                // ADMIN
                case 1:

                    int adminChoice;

                    do {

                        System.out.println("\n===== ADMIN MENU =====");
                        System.out.println("1. Add Product");
                        System.out.println("2. View Products");
                        System.out.println("3. Search Product");
                        System.out.println("4. Update Product");
                        System.out.println("5. Remove Product");
                        System.out.println("6. View Orders");
                        System.out.println("7. Back");

                        System.out.print("Enter choice: ");
                        adminChoice = sc.nextInt();

                        switch (adminChoice) {

                            case 1:

                                System.out.print("Enter Product ID: ");
                                int id = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter Product Name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter Price: ");
                                double price = sc.nextDouble();

                                System.out.print("Enter Quantity: ");
                                int quantity = sc.nextInt();

                                if (id <= 0 || price <= 0 || quantity < 0) {
                                    System.out.println("Invalid product details!");
                                    break;
                                }

                                Product p = new Product(
                                    id, name, price, quantity
                                );

                                service.addProduct(p);

                                break;

                            case 2:

                                service.viewProducts();

                                break;

                            case 3:

                                System.out.print("Enter Product ID: ");
                                int searchId = sc.nextInt();

                                Product product = service.searchProduct(searchId);

                                if (product != null) {
                                    System.out.println(product);
                                } else {
                                    System.out.println("Product not available!");
                                }

                                break;

                            case 4:

                                System.out.print("Enter Product ID: ");
                                int updateId = sc.nextInt();

                                System.out.print("Enter New Price: ");
                                double newPrice = sc.nextDouble();

                                System.out.print("Enter New Quantity: ");
                                int newQuantity = sc.nextInt();

                                if (newPrice <= 0 || newQuantity < 0) {
                                    System.out.println("Invalid details!");
                                    break;
                                }

                                service.updateProduct(
                                    updateId, newPrice, newQuantity
                                );

                                break;

                            case 5:

                                System.out.print("Enter Product ID: ");
                                int deleteId = sc.nextInt();

                                service.deleteProduct(deleteId);

                                break;

                            case 6:

                                service.viewOrders();

                                break;

                            case 7:

                                System.out.println("Returning to main menu.");

                                break;

                            default:

                                System.out.println("Invalid choice!");
                        }

                    } while (adminChoice != 7);

                    break;


                // CUSTOMER
                case 2:

                    System.out.println("\n===== CUSTOMER SECTION =====");
                    System.out.println("1. Register Customer");
                    System.out.println("2. Login");

                    System.out.print("Enter choice: ");
                    int customerChoice = sc.nextInt();

                    Customer customer = null;

                    switch (customerChoice) {

                        // REGISTER CUSTOMER
                        case 1:

                            System.out.print("Enter Customer ID: ");
                            int customerId = sc.nextInt();

                            sc.nextLine();

                            System.out.print("Enter Customer Name: ");
                            String customerName = sc.nextLine();

                            System.out.print("Enter Phone Number: ");
                            long phone = sc.nextLong();

                            if (customerId <= 0 || phone <= 0
                                    || customerName.trim().isEmpty()) {

                                System.out.println("Invalid customer details!");
                                break;
                            }

                            customer = new Customer(
                                customerId, customerName, phone
                            );

                            if (!service.createCustomer(customer)) {
                                customer = null;
                            }

                            break;


                        // LOGIN
                        case 2:

                            System.out.print("Enter Customer ID: ");
                            int loginId = sc.nextInt();

                            customer = service.searchCustomer(loginId);

                            if (customer == null) {

                                System.out.println(
                                    "Customer not found! Please register first."
                                );

                            } else {

                                System.out.println(
                                    "Welcome " + customer.getCustomer_name()
                                );
                            }

                            break;

                        default:

                            System.out.println("Invalid choice!");
                    }

                    if (customer == null) {
                        break;
                    }

                    // CUSTOMER OPERATIONS
                    int userChoice;

                    do {

                        System.out.println("\n===== CUSTOMER MENU =====");
                        System.out.println("1. View Products");
                        System.out.println("2. Search Product");
                        System.out.println("3. Add Product to Cart");
                        System.out.println("4. View Cart");
                        System.out.println("5. Remove Product from Cart");
                        System.out.println("6. Place Order");
                        System.out.println("7. Logout");

                        System.out.print("Enter choice: ");
                        userChoice = sc.nextInt();

                        switch (userChoice) {

                            case 1:

                                service.viewProducts();

                                break;

                            case 2:

                                System.out.print("Enter Product ID: ");
                                int pid = sc.nextInt();

                                Product result = service.searchProduct(pid);

                                if (result != null) {
                                    System.out.println(result);
                                } else {
                                    System.out.println("Product not available!");
                                }

                                break;

                            case 3:

                                System.out.print("Enter Product ID: ");
                                int addId = sc.nextInt();

                                System.out.print("Enter Quantity: ");
                                int addQuantity = sc.nextInt();

                                try {

                                    service.addToCart(
                                        customer.getCustomer_id(),
                                        addId,
                                        addQuantity
                                    );

                                } catch (InvalidProductException e) {

                                    System.out.println(e.getMessage());
                                }

                                break;

                            case 4:

                                service.viewCart(
                                    customer.getCustomer_id()
                                );

                                break;

                            case 5:

                                System.out.print("Enter Product ID: ");
                                int removeId = sc.nextInt();

                                service.removeFromCart(
                                    customer.getCustomer_id(),
                                    removeId
                                );

                                break;

                            case 6:

                                try {

                                    service.placeOrder(
                                        customer.getCustomer_id()
                                    );

                                } catch (InvalidProductException e) {

                                    System.out.println(e.getMessage());
                                }

                                break;

                            case 7:

                                System.out.println("Logged out successfully!");

                                break;

                            default:

                                System.out.println("Invalid choice!");
                        }

                    } while (userChoice != 7);

                    break;


                case 3:

                    System.out.println("Thank you for visiting!");
                    sc.close();
                    return;


                default:

                    System.out.println("Please enter a valid choice!");
            }
        }
    }
}
