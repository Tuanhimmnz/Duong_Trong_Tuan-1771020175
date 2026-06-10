public class MySQLOrderRepository implements OrderRepository {
    @Override
    public void saveOrder(String orderId, double amount) {
        System.out.println("[Database] Saved order " + orderId + " with amount " + amount + " to MySQL Database.");
    }
}
