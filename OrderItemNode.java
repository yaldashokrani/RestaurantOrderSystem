public class OrderItemNode {
    private OrderItem data;
    private OrderItemNode next;

    public OrderItemNode(OrderItem data) {
        this.data = data;
    }

    public OrderItem getData() {
        return data;
    }

    public void setData(OrderItem data) {
        this.data = data;
    }

    public OrderItemNode getNext() {
        return next;
    }

    public void setNext(OrderItemNode next) {
        this.next = next;
    }
}
