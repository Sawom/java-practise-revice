public class Notification {
    // Method Overriding + Runtime Polymorphism (Notification)
    public void send(String message){
        System.out.println("Sending generic notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void send(String message){
        System.out.println("Sending EMAIL: " + message);
    }
}

class SmsNotification extends Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}