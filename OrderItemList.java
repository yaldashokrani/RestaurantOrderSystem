public class OrderItemList {
    private OrderItemNode head;
    private OrderItemNode tail;

    public void add(OrderItem item) {
        OrderItemNode t = new OrderItemNode(item);
        if (head == null) {
            head = t;
            tail = t;
        } else {
            tail.setNext(t);
            tail = t;
        }
    }

    public double getTotal() {
        double sum = 0;
        OrderItemNode cur = head;
        while (cur != null) {
            sum += cur.getData().getSubtotal();
            cur = cur.getNext();
        }
        return sum;
    }

    public void printAll() {
        OrderItemNode cur = head;
        while (cur != null) {
            OrderItem oi = cur.getData();
            System.out.println("  " + oi.getQuantity() + " x "
            + oi.getFood().getName() + " = " + oi.getSubtotal());
            cur = cur.getNext();
        }
    }
}