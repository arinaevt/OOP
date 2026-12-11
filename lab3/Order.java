import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int id;
    private final User user;
    private final List<Product> products;
    private List<Product> missingProducts;
    private String status;
    private Picker picker;
    private Courier courier;
    private Warehouse warehouse;

    public Order(int id, User user) {
        this.id = id;
        this.user = user;
        this.products = new ArrayList<>();
        this.missingProducts = new ArrayList<>();
        this.status = "New";
    }

    public int getId() { return id; }
    public User getUser() { return user; }
    public List<Product> getProducts() { return products; }
    public List<Product> getMissingProducts() { return missingProducts; }

    public void setMissingProducts(List<Product> missing) {
        this.missingProducts = missing;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void addProduct(Product product) { products.add(product); }

    public void setPicker(Picker picker) { this.picker = picker; }
    public void setCourier(Courier courier) { this.courier = courier; }
    public void setWarehouse(Warehouse warehouse) { this.warehouse = warehouse; }

    public Picker getPicker() { return picker; }
    public Courier getCourier() { return courier; }
    public Warehouse getWarehouse() { return warehouse; }

    public boolean hasMissingProducts() {
        return !missingProducts.isEmpty();
    }

    public void cancel() {
        this.status = "Cancelled";
    }
}
