package SOLID.Coupling;

public class SmsSender implements NotificationService{
    public void sendNotification(String msg){
        System.out.println("Sending SMS: " + msg);
    }
}
