# EcommerceManagementSystem
Console-based E-Commerce Management System using Core Java
# 🛒 E-Commerce Management System

Hi! This is a simple console-based **E-Commerce Management System** that I built using **Core Java**. I created this mini project to practice Object-Oriented Programming (OOP) and Java Collections by building a real-world application from scratch.

It simulates a basic online store where an **Admin** can manage the inventory and a **Customer** can browse items, add them to a cart, and place orders.

---

## 📌 About the Project

The goal of this project was to move beyond basic syntax and see how different classes interact with each other in a working application. Through this project, I practiced structuring code into packages, handling invalid user inputs with custom exceptions, and managing data in memory using collections like `ArrayList` and `HashMap`.

---

## ✨ Features

### 👨‍💼 Admin Operations
* **Add Products:** Add new items with details like ID, name, price, and available stock.
* **View All Products:** Display the complete list of available products.
* **Search Product:** Find a specific product using its Product ID.
* **Update Product:** Modify the price and stock quantity of existing products.
* **Remove Product:** Delete a product from the store.
* **View Customer Orders:** Check all orders placed by customers.

### 🛍️ Customer Operations
* **Registration & Login:** Create a new customer account and log in to access store features.
* **Browse & Search:** View all available products or search for specific items.
* **Shopping Cart:** Add products to the cart, view current cart items, or remove items before checkout.
* **Place Orders:** Complete the purchase, which automatically updates product stock and records the order.

---

## 🛠️ Technologies & Tools Used

* **Language:** Core Java
* **IDE:** Eclipse IDE
* **Version Control:** Git & GitHub

---

## 🧠 Java Concepts Practiced

* **OOP Fundamentals:** Classes, Objects, Constructors, and Encapsulation
* **Java Collections Framework:** `ArrayList` and `HashMap`
* **Control Flow:** Loops (`while`, `for`) and Conditional Statements (`if-else`, `switch`)
* **Exception Handling:** `try-catch` blocks and a custom user-defined exception (`InvalidProductException`)

---

## 📂 Project Structure

```text
EcommerceManagementSystem
│
└── src
    └── com.ems
        ├── Test.java                    # Main class with console menu & entry point
        ├── Product.java                 # Model class for product details
        ├── Customer.java                # Model class for customer details
        ├── Cart.java                    # Handles shopping cart items and calculations
        ├── Order.java                   # Stores placed order details
        ├── EcommerceService.java        # Core business logic for admin & customer actions
        └── InvalidProductException.java # Custom exception for invalid product IDs/operations
