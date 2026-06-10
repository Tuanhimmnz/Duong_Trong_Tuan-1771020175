public class EmailNotificationService implements NotificationService {
    @Override
    public void sendNotification(String orderId) {
        System.out.println("[Notification] Email Sent: Order " + orderId + " processed successfully!");
    }
}
