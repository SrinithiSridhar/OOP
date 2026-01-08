package src;
import java.util.*;

public class Bank {

    private String bankName;
    private List<Customer> customers;   // Aggregation

    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = new ArrayList<>();
    }

    // Customer is created outside and then added
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void showCustomers() {
        System.out.println("Bank: " + bankName);
        for (Customer c : customers) {
            System.out.println("Customer: " + c.getName());
        }
    }
}


