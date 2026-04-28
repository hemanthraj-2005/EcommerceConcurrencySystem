import java.util.Random;

public class RestockTask implements Runnable {
    private InventoryManager inventory;

    public RestockTask(InventoryManager inventory) {
        this.inventory = inventory;
    }

    @Override
    public void run() {
        Random random = new Random();

        for (int i = 1; i <= 5; i++) {
            int productId = random.nextInt(3) + 1;
            int quantity = random.nextInt(5) + 1;

            inventory.restockProduct(productId, quantity);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}