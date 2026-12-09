package study.d_jdk;

public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendEmail(String to, String message) {
        System.out.println("email sent to: " + to + "message: " + message);
    }

    @Override
    public void sendSms(String to, String message) {
        System.out.println("sms sent to: " + to + "message: " + message);
    }
}
