
package com.ems;

public class Customer {

    private int customer_id;
    private String customer_name;
    private long phone_number;

    public Customer() {

    }

    public Customer(int customer_id, String customer_name,
                    long phone_number) {

        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.phone_number = phone_number;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public long getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(long phone_number) {
        this.phone_number = phone_number;
    }

    @Override
    public String toString() {

        return "Customer ID: " + customer_id +
               "\nCustomer Name: " + customer_name +
               "\nPhone Number: " + phone_number;
    }
}
