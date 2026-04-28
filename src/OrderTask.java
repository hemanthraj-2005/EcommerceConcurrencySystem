import java.util.Random;

public class OrderTask implements Runnable {
    private InventoryManager inventory;
    private String userName;

    public OrderTask(InventoryManager inventory, String userName) {
        this.inventory = inventory;
        this.userName = userName;
    }

    @Override
    public void run() {
        Random random = new Random();

        for (int i = 1; i <= 5; i++) {
            int productId = random.nextInt(3) + 1;
            int quantity = random.nextInt(3) + 1;

            boolean isVIP = random.nextBoolean();

            Order order = new Order(i, userName, productId, quantity, isVIP);
            inventory.purchaseProduct(order);

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}