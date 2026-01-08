
class Account {
    openAccount(): void {
        console.log("Account opened");
    }
}

class PremiumAccount extends Account {
    cashback(): void {
        console.log("Cashback applied");
    }
}

class VIPAccount extends PremiumAccount {
    prioritySupport(): void {
        console.log("Priority support enabled");
    }
}

const vip = new VIPAccount();
vip.openAccount();
vip.cashback();
vip.prioritySupport();
