package Factory;

public class EmailNotification implements Notification{
    public void send(){
        System.out.println("Sending email...");
    }
}
