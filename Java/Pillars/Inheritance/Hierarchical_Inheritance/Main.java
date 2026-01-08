// Parent class
class Employee {
    String companyName = "EI";
    int workingHours = 8;
}

// Child class 1
class Developer extends Employee {
    String programmingLanguage = "Java";
}

// Child class 2
class Tester extends Employee {
    String testingTool = "Selenium";
}

public class Main {
    public static void main(String[] args) {
        Developer dev = new Developer();
        System.out.println("Developer Details:");
        System.out.println("Company: " + dev.companyName);
        System.out.println("Working Hours: " + dev.workingHours);
        System.out.println("Language: " + dev.programmingLanguage);

        System.out.println();

        Tester test = new Tester();
        System.out.println("Tester Details:");
        System.out.println("Company: " + test.companyName);
        System.out.println("Working Hours: " + test.workingHours);
        System.out.println("Tool: " + test.testingTool);
    }
}
