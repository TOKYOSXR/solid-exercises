package services;

import interfaces.EmailSender;
import interfaces.PushSender;
import interfaces.SmsSender;

public class NotificationService {
    private EmailSender emailSender;
    private SmsSender smsSender;
    private PushSender pushSender;

    public NotificationService(EmailSender emailSender, SmsSender smsSender, PushSender pushSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
        this.pushSender = pushSender;
    }

    public void sendWelcome(String email, String Phone, String deviceToken) {
        emailSender.sendEmail(email, "Welcome!", "Thank you for joining us.");
        smsSender.sendSms(Phone, "Welcome to our service!");
        pushSender.sendPush(deviceToken, "Welcome aboard!");

    }
    
}
