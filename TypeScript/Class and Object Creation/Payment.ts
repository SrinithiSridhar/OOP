export class Payment {
    private pay_method: string;
    private amount: number;

    setMethod(method: string): void {
        this.pay_method = method;
    }

    setAmount(amount: number): void {
        this.amount = amount;
    }

    printDetails(): void {
        console.log(`Payment by: ${this.pay_method}  Amount: ${this.amount}`);
    }
}

