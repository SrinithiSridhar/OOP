public class Bank{
    String acc_name;
    float amount;
    //Parameterised Constructor 
    public Bank(String acc_name,float amount){
        this.acc_name = acc_name;
        this.amount = amount;
    }

    public void BankBalance() {
        System.out.println("Account Holder name is " + this.acc_name);
        System.out.println("Bank Balance " + this.amount);
    }

    public static void main(String[] args) {
        //Object Creation 
        Bank obj1 = new Bank("Srinithi",20000);
        Bank obj2 = new Bank("Srinesh",25000);

        obj1.BankBalance();
        System.out.println(" ");
        obj2.BankBalance();
    }
}