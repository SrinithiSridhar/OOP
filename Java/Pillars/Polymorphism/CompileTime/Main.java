class SmartHome {

    // Turn on a single device
    void turnOn(String device) {
        System.out.println(device + " is turned ON!");
    }

    // Turn on multiple devices
    void turnOn(String device1, String device2) {
        System.out.println(device1 + " and " + device2 + " are turned ON!");
    }

    // Turn on devices for specific hours
    void turnOn(String device, int hours) {
        System.out.println(device + " is turned ON for " + hours + " hours!");
    }
}

public class Main{
    public static void main(String[] args) {
        SmartHome home = new SmartHome();

        home.turnOn("Light");
        home.turnOn("Fan", "Heater");
        home.turnOn("AC", 5);
    }
}
