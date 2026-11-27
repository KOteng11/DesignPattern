package SOLID.Builder;

public class UserMigrationService {
    public void migrateUser() {
        User user = new User.UserBuilder()
                .setAge(32)
                .setName("Kingsley")
                .setEmail("kingsley@gmail.com")
                .build();


        System.out.println("User migrated -> " + user);
    }
}
