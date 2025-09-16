package implementations;

public class PushNoitfier implements interfaces.PushSender {
    public void sendPush(String deviceId, String message){
        System.out.println("Sending Push Notification to device " + deviceId + " : " + message);
    }
    
}
