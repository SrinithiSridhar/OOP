class Animal{

    int age;
    String name;
    public Animal(String name,int age)
    {
        this.name = name;
        this.age = age;
    }

}
class Wild_Animal extends  Animal{
    public Wild_Animal(String name,int age){
        super(name,age);
    }

    public void print_details(){
        System.out.println("Animal :"+name);
        System.out.println("Age :"+ age);
    }

}
class Main{
    public static void main(String[] args) {
        Wild_Animal obj = new Wild_Animal("Elephant",7);
        obj.print_details();
        
    }
}