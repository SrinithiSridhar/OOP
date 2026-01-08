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
