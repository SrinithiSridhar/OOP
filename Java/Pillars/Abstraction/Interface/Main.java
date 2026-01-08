// Interface
interface Notification {
    void sendMessage();   // abstract method
}

// Implementation class 1
class EmailNotification implements Notification {
    public void sendMessage() {
        System.out.println("Sending notification via Email.");
    }
}

// Implementation class 2
class SMSNotification implements Notification {
    public void sendMessage() {
        System.out.println("Sending notification via SMS.");
    }
}

// Implementation class 3
class AppNotification implements Notification {
    public void sendMessage() {
        System.out.println("Sending notification via Mobile App.");
    }
}

// Main class
public class Main{
    public static void main(String[] args) {
        Notification notify;

        notify = new EmailNotification();
        notify.sendMessage();

        notify = new SMSNotification();
        notify.sendMessage();

        notify = new AppNotification();
        notify.sendMessage();
    }
}
