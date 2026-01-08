class Payment{
    String pay_method;
    float amount;

    public void setMethod(String pay_method){
        this.pay_method=pay_method;
    }
    public void setAmount(float amount)
    {
        this.amount=amount;
    }

    public void printdetails()
    {
        System.out.println(" Payment by : "+pay_method +"  Amount :" +amount);
    }
}


public class Main{
public static void main(String[] args)
{
    // Object created for class Payment using new
    Payment obj = new Payment();
    
    //Set the attributes
    obj.setMethod("UPI");
    obj.setAmount(1250000);

    // Print the details 
    obj.printdetails();
}
}


