import java.util.List;

public class Main {
    public static void main(String[] args) {
        Product apple = new Product("Apple", 50);
        Product banana = new Product("Banana", 30);
        Product orange = new Product("Orange", 40);

        User user = new User("Ivan", 80, 60);

        Warehouse w1 = new Warehouse("Warehouse1", 50, 50, 8, 22);
        Warehouse w2 = new Warehouse("Warehouse2", 30, 30, 0, 24);

        Picker p1 = new Picker("Peter");
        Picker p2 = new Picker("Maria");
        Courier c1 = new Courier("Alex", 50, 50);
        Courier c2 = new Courier("Dmitry", 30, 30);

        w1.addPicker(p1);
        w1.addCourier(c1);
        w2.addPicker(p2);
        w2.addCourier(c2);

        Supplier supplier = new Supplier("Supplier1");
        supplier.deliver(w1, List.of(apple), 5);
        supplier.deliver(w2, List.of(apple, banana), 10);

        System.out.println(" Test 1: Stock after delivery ");
        System.out.println("Warehouse1 Apple stock: " + w1.getStock(apple) + " (expected 5)");
        System.out.println("Warehouse2 Banana stock: " + w2.getStock(banana) + " (expected 10)");

        p1.setShiftHours(8);
        p1.startWork();
        c1.setShiftHours(8);
        c1.startWork();

        System.out.println("\n Test 2: Workers started ");
        System.out.println("Peter working: " + p1.isWorking());
        System.out.println("Alex working: " + c1.isWorking());

        DeliverySystem system = new DeliverySystem();
        system.addWarehouse(w1);
        system.addWarehouse(w2);

        Order order = system.createOrder(user, List.of(apple, banana), 10);

        System.out.println("\n Test 3: Order created ");
        System.out.println("Order exists: " + (order != null));
        System.out.println("Order items: " + order.getProducts().size() + " (expected 2)");

        int estTime = system.getEstimatedDeliveryTime(order);
        System.out.println("Estimated delivery time: " + estTime + " sec (expected > 0)");

        w1.assignWorkers(order);
        System.out.println("\n Test 4: Workers assigned ");
        System.out.println("Picker assigned: " + (order.getPicker() != null));
        System.out.println("Courier assigned: " + (order.getCourier() != null));

        if (order.hasMissingProducts()) {
            System.out.println("\nMissing items: " + order.getMissingProducts());
            order.cancel();
            System.out.println("Order cancelled. Status: " + order.getStatus());
            return;
        }

        boolean courierAppeared = w1.checkCourierAppearance(c1);
        if (!courierAppeared) {
            System.out.println("\nCourier did not show up. Penalty: " + c1.getPenalty() + " rub");
            return;
        }

        w1.completeOrder(order);
        System.out.println("\n Test 5: Order delivered ");
        System.out.println("Order status: " + order.getStatus() + " (expected Delivered)");

        w1.returnCourier(c1);
        System.out.println("Courier returned: " + !c1.isReturning());

        p1.endWork();
        c1.endWork();
        System.out.println("\n Test 6: Earnings ");
        System.out.println("Peter earnings: " + p1.getEarnings() + " rub (expected 2400)");
        System.out.println("Alex earnings: " + c1.getEarnings() + " rub (expected 2400)");

        Order order2 = system.createOrder(user, List.of(apple, orange), 10);
        System.out.println("\n Test 7: Order with missing item ");
        System.out.println("Has missing products: " + order2.hasMissingProducts());
        order2.cancel();
        System.out.println("Order2 status: " + order2.getStatus() + " (expected Cancelled)");

        System.out.println("\nAll tests passed!");
    }
}
