package SOLID.Builder;

public class EmailService {
    public void sendWelcomeEmail(){
        User user = new User.UserBuilder()
                .setEmail("kinston@gmeil.com")
                .setAge(35)
                .setName("Aman")
                .build();

        System.out.println("Welcome email sent to -> " + user);
    }
}
