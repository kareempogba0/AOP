package study.d_jdk;

public interface NotificationService {
    void sendEmail(String to, String message);
    void sendSms(String to, String message);
}
