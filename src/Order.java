public class Order {
    int orderId;
    String userName;
    int productId;
    int quantity;
    boolean isVIP;

    public Order(int orderId, String userName, int productId, int quantity, boolean isVIP) {
        this.orderId = orderId;
        this.userName = userName;
        this.productId = productId;
        this.quantity = quantity;
        this.isVIP = isVIP;
    }
}