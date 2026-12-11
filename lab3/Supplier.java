import java.util.List;

public class Supplier {
    private final String name;

    public Supplier(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void deliver(Warehouse warehouse, List<Product> products, int quantity) {
        for (Product p : products) {
            warehouse.replenishStock(p, quantity);
        }
    }
}
