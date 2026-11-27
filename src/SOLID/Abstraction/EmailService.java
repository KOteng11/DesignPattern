package SOLID.Abstraction;

public class EmailService {
    public void sendEmail(){
        connect();
        authenticate();
        log();
        disconnect();
        System.out.println("Sending email...");
    }

    private void connect(){
        System.out.println("Connecting to email server...");
    }

    private void authenticate(){
        System.out.println("authenticating...");
    }

    private void disconnect(){
        System.out.println("Disconnecting from email server...");
    }

    private void log(){
        System.out.println("Logging the server info...");
    }
}
