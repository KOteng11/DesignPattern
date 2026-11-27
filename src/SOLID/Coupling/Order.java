package SOLID.Coupling;

public class Order{
    private NotificationService emailNotification;

    public Order(NotificationService emailNotification){
        this.emailNotification = emailNotification;
    }
    public void placeOrder(){
        emailNotification.sendNotification("Order placed successfully");
    }
}
