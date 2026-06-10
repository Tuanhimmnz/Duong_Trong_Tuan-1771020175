public interface OrderRepository {
    void saveOrder(String orderId, double amount);
}
