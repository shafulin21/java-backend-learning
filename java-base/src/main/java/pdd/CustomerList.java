package pdd;

import static java.lang.reflect.Array.getInt;

public class CustomerList {
    Customer[] customers;
    int total = 0;

    public CustomerList(int totalCustomer) {
        customers = new Customer[totalCustomer];
    }

    public boolean addCustomer(Customer customer) {
        if (total >= customers.length) {
            System.out.println("数组长度不够");
            return false;
        } else {
            customers[total] = customer;
            return true;
        }
    }

    public boolean replaceCustomer(int index, Customer cust) {
        if (index < total && index >= 0) {
            customers[index - 1] = cust;
            return true;
        }
        return false;
    }

    public boolean deleteCustomer(int index) {
        if (index < total && index >= 0) {
            customers[index - 1] = null;
            return true;
        }
        return false;
    }

    public Customer getCustomer(int index) {
        return this.customers[index - 1];
    }

    public Customer[] getAllCustomers() {
        return this.customers;
    }

    public int getTotal() {
        return this.total;
    }
}
