public class OrderNode {
    private Order data;
    private OrderNode next;

    public OrderNode(Order data) {
        this.data = data;
    }

    public Order getData() {
        return data;
    }

    public void setData(Order data) {
        this.data = data;
    }

    public OrderNode getNext() {
        return next;
    }

    public void setNext(OrderNode next) {
        this.next = next;
    }
}
