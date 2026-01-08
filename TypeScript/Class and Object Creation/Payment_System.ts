import { Payment } from "./Payment";
class Payment_System {
    static main(): void {

        // Object creation
        const obj1 = new Payment();
        const obj2 = new Payment();

        // Object 1
        console.log("Method calling from Obj 1");
        obj1.setMethod("UPI");
        obj1.setAmount(1250000);
        obj1.printDetails();

        // Object 2
        console.log("Method calling from Obj 2");
        obj2.setMethod("Cash");
        obj2.setAmount(1250000);
        obj2.printDetails();
    }
}

// Call main method
Payment_System.main();


