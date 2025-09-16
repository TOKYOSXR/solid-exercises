package implementations;

public class EmailNotifier implements interfaces.EmailSender {
    public void sendEmail(String to, String subject, String body){
        System.out.println("Sending Email to " + to + " with subject: " + subject + " and body: " + body);
    }
    
}
