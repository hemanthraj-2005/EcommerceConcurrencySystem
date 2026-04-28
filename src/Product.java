import java.util.concurrent.locks.ReentrantLock;

public class Product {
    int id;
    String name;
    int stock;
    double price;
    ReentrantLock lock;

    public Product(int id, String name, int stock, double price) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.lock = new ReentrantLock();
    }
}