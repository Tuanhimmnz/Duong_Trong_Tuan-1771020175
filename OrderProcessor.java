public class OrderProcessor {
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    // Dependency Injection qua Constructor (DIP)
    public OrderProcessor(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public void processOrder(String orderId, double amount, DiscountStrategy discountStrategy) {
        // 1. Tính toán giảm giá (Strategy Pattern - OCP)
        double finalAmount = discountStrategy.applyDiscount(amount);

        System.out.println("--- Processing Order: " + orderId + " ---");
        System.out.println("Final amount calculated: $" + finalAmount);

        // 2. Lưu trữ cơ sở dữ liệu (SRP & DIP)
        orderRepository.saveOrder(orderId, finalAmount);

        // 3. Gửi thông báo (SRP & DIP)
        notificationService.sendNotification(orderId);
    }
}
