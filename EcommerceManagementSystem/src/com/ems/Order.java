
package com.ems;

public class Order {

    private int order_id;
    private Customer customer;
    private double total_amount;
    private String order_status;

    public Order() {

    }

    public Order(int order_id, Customer customer,
                 double total_amount, String order_status) {

        this.order_id = order_id;
        this.customer = customer;
        this.total_amount = total_amount;
        this.order_status = order_status;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public String getOrder_status() {
        return order_status;
    }

    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }

    @Override
    public String toString() {

        return "Order ID: " + order_id +
               "\nCustomer Name: " + customer.getCustomer_name() +
               "\nTotal Amount: " + total_amount +
               "\nOrder Status: " + order_status;
    }
}
