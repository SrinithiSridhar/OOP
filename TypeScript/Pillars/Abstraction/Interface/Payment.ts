interface Payment {
    pay(): void;
}

class UPI implements Payment {
    pay(): void {
        console.log("Payment done using UPI");
    }
}

class cash implements Payment{
    pay(): void {
        console.log("Payment done using cash on delivery");
    }
}

const upiPayment = new UPI();
upiPayment.pay(); 
const cashPayment = new cash();
cashPayment.pay(); 