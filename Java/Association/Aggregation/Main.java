import src.*;
public class Main {
    public static void main(String[] args) {

        Customer c1 = new Customer("Srinithi");
        Customer c2 = new Customer("Srinesh");

        Bank bank = new Bank("SBI");
        bank.addCustomer(c1);
        bank.addCustomer(c2);

        bank.showCustomers();
    }
}
