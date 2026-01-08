// Interface
interface MessageService {
    void sendMessage();
}

// Implementation 1
class EmailService implements MessageService {
    public void sendMessage() {
        System.out.println("Message sent via Email");
    }
}

// Implementation 2
class SMSService implements MessageService {
    public void sendMessage() {
        System.out.println("Message sent via SMS");
    }
}

// Loosely coupled class
class Notification {

    private MessageService service;   // Depends on interface

    public Notification(MessageService service) {
        this.service = service;
    }

    public void notifyUser() {
        service.sendMessage();
    }
}

// Main class
public class Main{

    public static void main(String[] args) {

        MessageService email = new EmailService();
        Notification notify1 = new Notification(email);
        notify1.notifyUser();

        MessageService sms = new SMSService();
        Notification notify2 = new Notification(sms);
        notify2.notifyUser();
    }
}


