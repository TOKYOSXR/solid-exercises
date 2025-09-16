package infrastructure;

import domain.EmailService;

public class SmtpEmailServices implements EmailService {
    public void sendWelcome(String email){
        System.out.println("Sending welcome email to " + email + " via SMTP");
    }
}
