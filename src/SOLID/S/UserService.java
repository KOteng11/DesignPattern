package SOLID.S;

public class UserService {
    private NotificationService emailSender;

    public UserService(NotificationService emailSender){
        this.emailSender = emailSender;
    }
    public void register(User user){
        // Register user logic...
        // Send email
        emailSender.sendNotification(user.getEmail(), "Welcome to our platform");
    }
}
