// Superclass
class Payment {
    pay(amount: number): void {
        console.log(`Paying Rs${amount} using generic payment method.`);
    }
}

// Subclass 1
class CreditCardPayment extends Payment {
    pay(amount: number): void {
        console.log(`Paying Rs${amount} using Credit Card.`);
    }
}

// Subclass 2
class PayPalPayment extends Payment {
    pay(amount: number): void {
        console.log(`Paying Rs${amount} using PayPal.`);
    }
}

// Subclass 3
class CryptoPayment extends Payment {
    pay(amount: number): void {
        console.log(`Paying Rs${amount} using Cryptocurrency.`);
    }
}

// Main
let myPayment: Payment;

myPayment = new CreditCardPayment();
myPayment.pay(100.50);

myPayment = new PayPalPayment();
myPayment.pay(75.25);

myPayment = new CryptoPayment();
myPayment.pay(250);
