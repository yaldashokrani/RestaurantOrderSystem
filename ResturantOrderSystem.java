public class ResturantOrderSystem {
    private LinkedQueue queue = new LinkedQueue();

    public void addNewOrder(Order order) {
        queue.enqueue(order);
        System.out.println("Order added for " + order.getCustomerName());
    }

    public void processNextOrder() {
        Order order = queue.dequeue();
        if (order == null) {
            return;
        }
        System.out.println("Customer: " + order.getCustomerName());
        order.getItems().printAll();
        System.out.println("Total: " + order.getTotal());
    }

    public double getTotalPrice() {
        return queue.getTotalValue();
    }
}