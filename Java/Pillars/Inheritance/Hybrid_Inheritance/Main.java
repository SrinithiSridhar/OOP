// Parent class
class Hospital {
    String hospitalName = "City Hospital";
    int totalBeds = 500;
}

// Child class (single inheritance)
class Staff extends Hospital {
    int totalStaff = 100;
}

// Child class (multilevel inheritance)
class Doctor extends Staff {
    String specialization = "Cardiology";
}

public class Main{
    public static void main(String[] args) {
        Doctor d = new Doctor();

        System.out.println("Hospital: " + d.hospitalName);
        System.out.println("Total Beds: " + d.totalBeds);
        System.out.println("Total Staff: " + d.totalStaff);
        System.out.println("Doctor Specialization: " + d.specialization);
    }
}
