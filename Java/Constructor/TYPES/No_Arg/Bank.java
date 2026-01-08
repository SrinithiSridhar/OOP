
public class Bank{
    private final String acc_name;
    private final int amount;

    // No Argument constructor
    public Bank() {
        this.acc_name = "Srinithi Sridhar";
        this.amount = 2000;
    }

    // Method to print account_balance
    public void BankBalance() {
        System.out.println("Account Holder name is " + this.acc_name);
        System.out.println("Bank Balance " + this.amount);
    }

    // Main method to test the Person class
    public static void main(String[] args) {
        // Create an instance of the No_arg class
        Bank obj = new Bank();

        // Call the bankbalance method to get the amount
        obj.BankBalance();
    }
}

