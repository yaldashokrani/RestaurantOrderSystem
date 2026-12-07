public class Order {
    private String customerName;
    private OrderItemList items;

    public Order(String customerName) {
        this.customerName = customerName;
        this.items = new OrderItemList();
    }

    public String getCustomerName() {
        return customerName;
    }

    public OrderItemList getItems() {
        return items;
    }

    public void addItem(FoodItem food, int quantity) {
        items.add(new OrderItem(food, quantity));
    }

    public double getTotal() {
        return items.getTotal();
    }
}
