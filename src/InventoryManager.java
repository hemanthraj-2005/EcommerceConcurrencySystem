import java.util.*;

public class InventoryManager {
    private Map<Integer, Product> products = new HashMap<>();
    private Queue<Order> waitingQueue = new LinkedList<>();

    private int successfulOrders = 0;
    private int failedOrders = 0;
    private double totalRevenue = 0;

    public void addProduct(Product product) {
        products.put(product.id, product);
    }

    public boolean purchaseProduct(Order order) {
        Product product = products.get(order.productId);

        if (product == null) {
            System.out.println(order.userName + " failed: Product not found.");
            failedOrders++;
            return false;
        }

        product.lock.lock();

        try {
            System.out.println(order.userName + " is trying to buy " + order.quantity + " " + product.name);

            if (product.stock >= order.quantity) {
                if (!processPayment(order.userName)) {
                    failedOrders++;
                    System.out.println(order.userName + " payment failed. Order cancelled.");
                    return false;
                }

                product.stock -= order.quantity;
                successfulOrders++;
                totalRevenue += product.price * order.quantity;

                System.out.println(order.userName + " purchased " + order.quantity + " " + product.name);
                return true;
            } else {
                waitingQueue.add(order);
                System.out.println(order.userName + " moved to waiting queue for " + product.name);
                return false;
            }
        } finally {
            product.lock.unlock();
        }
    }

    private boolean processPayment(String userName) {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return Math.random() > 0.15;
    }

    public void restockProduct(int productId, int quantity) {
        Product product = products.get(productId);

        if (product == null) {
            return;
        }

        product.lock.lock();

        try {
            product.stock += quantity;
            System.out.println("Admin restocked " + product.name + " +" + quantity);

            processWaitingQueue();
        } finally {
            product.lock.unlock();
        }
    }

    private void processWaitingQueue() {
        Iterator<Order> iterator = waitingQueue.iterator();

        while (iterator.hasNext()) {
            Order order = iterator.next();
            Product product = products.get(order.productId);

            if (product != null && product.stock >= order.quantity) {
                product.stock -= order.quantity;
                successfulOrders++;
                totalRevenue += product.price * order.quantity;

                System.out.println(order.userName + " order completed from waiting queue");
                iterator.remove();
            }
        }
    }

    public void printInventory() {
        System.out.println("\n===== Final Inventory =====");

        for (Product product : products.values()) {
            System.out.println(product.name + " remaining stock: " + product.stock);
        }
    }

    public void printAnalytics() {
        System.out.println("\n===== Final Analytics =====");
        System.out.println("Successful Orders: " + successfulOrders);
        System.out.println("Cancelled / Payment Failed Orders: " + failedOrders);
        System.out.println("Total Revenue: ₹" + totalRevenue);
        System.out.println("Pending Orders in Waiting Queue: " + waitingQueue.size());

        boolean consistent = true;

        for (Product product : products.values()) {
            if (product.stock < 0) {
                consistent = false;
                break;
            }
        }

        if (consistent) {
            System.out.println("Data Consistency: Maintained");
        } else {
            System.out.println("Data Consistency: Failed");
        }
    }
}