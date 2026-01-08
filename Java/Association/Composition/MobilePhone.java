public class MobilePhone {

    private Battery battery;   // Composition

    public MobilePhone() {
        this.battery = new Battery(); // phone creates and owns battery
    }

    public void showPhoneStatus() {
        battery.showStatus();
        System.out.println("Phone is ON");
    }
}


