// Superclass
class Payment {
    void pay(double amount) {
        System.out.println("Paying Rs" + amount + " using generic payment method.");
    }
}

// Subclass 1
class CreditCardPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paying Rs" + amount + " using Credit Card.");
    }
}

// Subclass 2
class PayPalPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paying Rs" + amount + " using PayPal.");
    }
}

// Subclass 3
class CryptoPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paying Rs" + amount + " using Cryptocurrency.");
    }
}

public class Main{
    public static void main(String[] args) {
        Payment myPayment;

        myPayment = new CreditCardPayment();
        myPayment.pay(100.50);  // Output: Paying $100.5 using Credit Card.

        myPayment = new PayPalPayment();
        myPayment.pay(75.25);   // Output: Paying $75.25 using PayPal.

        myPayment = new CryptoPayment();
        myPayment.pay(250);     // Output: Paying $250 using Cryptocurrency.
    }
}
