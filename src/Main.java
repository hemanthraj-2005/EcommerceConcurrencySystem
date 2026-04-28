public class Main {
    public static void main(String[] args) throws InterruptedException {
        InventoryManager inventory = new InventoryManager();

        inventory.addProduct(new Product(1, "Laptop", 10, 60000));
        inventory.addProduct(new Product(2, "Phone", 15, 30000));
        inventory.addProduct(new Product(3, "Headphones", 20, 2000));

        Thread[] users = new Thread[8];

        for (int i = 0; i < users.length; i++) {
            users[i] = new Thread(new OrderTask(inventory, "User-" + (i + 1)));
            users[i].start();
        }

        Thread admin = new Thread(new RestockTask(inventory));
        admin.start();

        for (Thread user : users) {
            user.join();
        }

        admin.join();

        inventory.printInventory();
        inventory.printAnalytics();
    }
}