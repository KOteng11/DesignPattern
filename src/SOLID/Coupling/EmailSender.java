package SOLID.Coupling;

public class EmailSender implements NotificationService{
    public void sendNotification(String msg){
        // Email sending logic
        System.out.println("Sending email: " + msg);
    }
}
