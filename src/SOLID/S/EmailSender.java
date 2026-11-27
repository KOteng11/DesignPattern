package SOLID.S;

public class EmailSender implements NotificationService{
    public void sendNotification(String email, String msg){
        System.out.println("Sending email to " + email + ": " + msg);
    }
}
