public class OrderItem {
    private FoodItem food;
    private int quantity;

    public OrderItem(FoodItem food, int quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    public FoodItem getFood() {
        return food;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return food.getPrice() * quantity;
    }
}
