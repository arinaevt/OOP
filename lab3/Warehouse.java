import java.util.*;

public class Warehouse {
    private final String name;
    private final int coordX;
    private final int coordY;
    private final Map<Product, Integer> stock;
    private final List<Picker> pickers;
    private final List<Courier> couriers;
    private final List<Order> orders;
    private final int openHour;
    private final int closeHour;

    public Warehouse(String name, int coordX, int coordY, int openHour, int closeHour) {
        this.name = name;
        this.coordX = coordX;
        this.coordY = coordY;
        this.stock = new HashMap<>();
        this.pickers = new ArrayList<>();
        this.couriers = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.openHour = openHour;
        this.closeHour = closeHour;
    }

    public String getName() { return name; }
    public int getCoordX() { return coordX; }
    public int getCoordY() { return coordY; }

    public boolean isOpen(int currentHour) {
        return currentHour >= openHour && currentHour < closeHour;
    }

    public void addPicker(Picker picker) { pickers.add(picker); }
    public void addCourier(Courier courier) { couriers.add(courier); }

    public void replenishStock(Product product, int quantity) {
        stock.put(product, stock.getOrDefault(product, 0) + quantity);
    }

    public int getStock(Product product) {
        return stock.getOrDefault(product, 0);
    }

    public Order createOrder(User user, List<Product> requested) {
        Order order = new Order(orders.size() + 1, user);
        order.setWarehouse(this);
        List<Product> missing = new ArrayList<>();
        for (Product p : requested) {
            if (stock.getOrDefault(p, 0) > 0) {
                order.addProduct(p);
                stock.put(p, stock.get(p) - 1);
            } else {
                missing.add(p);
            }
        }
        order.setMissingProducts(missing);
        orders.add(order);
        return order;
    }

    public Picker getAvailablePicker() {
        for (Picker p : pickers) {
            if (p.isWorking()) return p;
        }
        return null;
    }

    public Courier getAvailableCourier() {
        for (Courier c : couriers) {
            if (c.isWorking() && !c.isReturning()) return c;
        }
        return null;
    }

    public void assignWorkers(Order order) {
        Picker picker = getAvailablePicker();
        Courier courier = getAvailableCourier();
        if (picker != null) order.setPicker(picker);
        if (courier != null) order.setCourier(courier);
    }

    public int calculatePickTime(Order order) {
        return order.getProducts().size() * 45;
    }

    public int calculateDeliveryTime(Order order) {
        User user = order.getUser();
        double dist = Math.sqrt(Math.pow(coordX - user.getCoordX(), 2)
                              + Math.pow(coordY - user.getCoordY(), 2));
        return (int) (dist * 30) + 60 + 60;
    }

    public int calculateReturnTime(Order order) {
        User user = order.getUser();
        double dist = Math.sqrt(Math.pow(coordX - user.getCoordX(), 2)
                              + Math.pow(coordY - user.getCoordY(), 2));
        return (int) (dist * 30);
    }

    public void completeOrder(Order order) {
        order.setStatus("Доставлен");
        order.getCourier().setReturning(true);
    }

    public void returnCourier(Courier courier) {
        courier.setReturning(false);
    }

    public boolean checkCourierAppearance(Courier courier) {
        if (!courier.shouldAppear()) {
            courier.addPenalty(500);
            return false;
        }
        return true;
    }
}
