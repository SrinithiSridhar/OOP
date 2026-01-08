
class Payment {
    pay(): void {
        console.log("Generic payment");
    }
}

class UPIPayment extends Payment {
    pay(): void {
        console.log("Paid using UPI");
    }
}

class CardPayment extends Payment {
    pay(): void {
        console.log("Paid using Card");
    }
}

let p: Payment;

p = new UPIPayment();
p.pay();

p = new CardPayment();
p.pay();
