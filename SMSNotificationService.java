public class SMSNotificationService implements NotificationService {
    @Override
    public void sendNotification(String orderId) {
        System.out.println("[Notification] SMS Sent: Order " + orderId + " processed successfully!");
    }
}
