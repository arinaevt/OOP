import java.util.*;

public class DeliverySystem {
    private final List<Warehouse> warehouses;

    public DeliverySystem() {
        this.warehouses = new ArrayList<>();
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public Warehouse getBestWarehouse(User user, int currentHour) {
        Warehouse best = null;
        double minTime = Double.MAX_VALUE;

        for (Warehouse w : warehouses) {
            if (!w.isOpen(currentHour)) continue;
            double dist = user.distanceTo(w.getCoordX(), w.getCoordY());
            if (dist < minTime) {
                minTime = dist;
                best = w;
            }
        }
        return best;
    }

    public Order createOrder(User user, List<Product> requested, int currentHour) {
        Warehouse warehouse = getBestWarehouse(user, currentHour);
        if (warehouse == null) return null;
        return warehouse.createOrder(user, requested);
    }

    public int getEstimatedDeliveryTime(Order order) {
        Warehouse warehouse = order.getWarehouse();
        if (warehouse == null) return -1;
        return warehouse.calculatePickTime(order) + warehouse.calculateDeliveryTime(order);
    }
}
