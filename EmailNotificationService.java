public class EmailNotificationService implements NotificationService {

    @Override
    public void sendEmailNotification(String email, String message) {
        System.out.println("Email sent to " + email + ": " + message);
    }
}