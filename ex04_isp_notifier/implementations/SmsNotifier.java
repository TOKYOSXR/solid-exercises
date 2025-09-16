package implementations;

public class SmsNotifier implements interfaces.SmsSender {
    public void sendSms(String phone, String text){
        System.out.println("Sending SMS to " + phone + " : " + text);
    }
}
