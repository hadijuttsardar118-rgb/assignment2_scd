public class MegaSystemManager {
    private UserType userType = UserType.REGULAR;

    public void processOrder(Order order) {
        System.out.println("Processing order for: " + order.getPrice());
        // Logic moved from the old processOrder method
    }

    public static void main(String[] args) {
        MegaSystemManager manager = new MegaSystemManager();
        Order myOrder = new Order("Ali", 101, 2, 999.99);
        manager.processOrder(myOrder);
        
        ShippingService shipping = new ShippingService();
        System.out.println("Shipping cost: " + shipping.calculateShipping(35));
    }
}