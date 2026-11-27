package SOLID.Builder;

public class Main {
    public static void main(String[] args) {
        new EmailService().sendWelcomeEmail();
        new UserMigrationService().migrateUser();
        new LoginService().registerUser("Frank", 21, "frank@gmail.com", "Accra");
    }
}
