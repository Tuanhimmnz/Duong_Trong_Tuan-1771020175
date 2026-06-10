public class Main {
    public static void main(String[] args) {
        // Khởi tạo các công nghệ cụ thể
        OrderRepository mysqlRepo = new MySQLOrderRepository();
        NotificationService emailService = new EmailNotificationService();
        NotificationService smsService = new SMSNotificationService();

        // Kịch bản 1: Đơn hàng A dùng giảm giá phần trăm (PERCENTAGE) gửi Email
        System.out.println("=== TEST CASE 1 ===");
        OrderProcessor processor1 = new OrderProcessor(mysqlRepo, emailService);
        processor1.processOrder("ORD-001", 200.0, new PercentageDiscount());
        System.out.println();

        // Kịch bản 2: Đơn hàng B dùng giảm giá cố định (FIXED) gửi SMS
        System.out.println("=== TEST CASE 2 ===");
        OrderProcessor processor2 = new OrderProcessor(mysqlRepo, smsService);
        processor2.processOrder("ORD-002", 150.0, new FixedDiscount());
        System.out.println();
    }
}
