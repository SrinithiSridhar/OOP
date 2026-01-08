
class User {
    login(): void {
        console.log("User logged in");
    }
}

class Customer extends User {
    placeOrder(): void {
        console.log("Order placed successfully");
    }
}

const c = new Customer();
c.login();
c.placeOrder();
