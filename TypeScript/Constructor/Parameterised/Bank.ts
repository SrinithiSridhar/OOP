class Bank {
    private acc_name: string;
    private amount: number;

    // Parameterized Constructor
    constructor(acc_name: string, amount: number) {
        this.acc_name = acc_name;
        this.amount = amount;
    }

    BankBalance(): void {
        console.log("Account Holder name is " + this.acc_name);
        console.log("Bank Balance " + this.amount);
    }
}

// Object Creation
const obj1 = new Bank("Srinithi", 20000);
const obj2 = new Bank("Srinesh", 25000);

obj1.BankBalance();
console.log(" ");
obj2.BankBalance();
