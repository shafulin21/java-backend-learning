package object;

import object.Customer;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Bank {
    private Customer[] customers;
    private int numberOfCustomer;

    public Bank(int size) {
        customers = new Customer[size];
        numberOfCustomer = 0;
    }

    public void addCustomer(String firstName, String lastName) {
        if (numberOfCustomer == customers.length) {
            customers = Arrays.copyOf(customers, customers.length * 2);
        }
        customers[numberOfCustomer] = new Customer(firstName, lastName);
        numberOfCustomer++;

    }

    public int getNumberOfCustomer() {
        return numberOfCustomer;
    }

    public Customer getCustomer(int index) {
        return customers[index];
    }
}
