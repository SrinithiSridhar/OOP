

public class Payment_System{
public static void main(String[] args)
{
    // Object created for class Payment using new
    Payment obj1 = new Payment();
    Payment obj2 = new Payment();

//Object 1   
System.out.println("Method calling from Obj 1");

    //Set the attributes
    obj1.setMethod("UPI");
    obj1.setAmount(1250000);

    // Print the details 
    obj1.printdetails();
    

//Object 2 
System.out.println("Method calling from Obj 2");
     //Set the attributes
    obj1.setMethod("Cash");
    obj1.setAmount(1250000);

    // Print the details 
    obj1.printdetails();

}
}




