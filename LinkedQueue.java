public class LinkedQueue {
    private OrderNode front;
    private OrderNode rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(Order order) {
        OrderNode t = new OrderNode(order);
        if (front == null) {
            front = t;
            rear = t;
        } else {
            rear.setNext(t);
            rear = t;
        }
    }

    public Order dequeue() {
        if (front == null) {
            System.err.println("Queue is empty");
            return null;
        }
        OrderNode t = front;
        front = front.getNext();
        if (front == null) {
            rear = null;
        }
        return t.getData();
    }

    public Order peek() {
        if (front == null) {
            System.err.println("Queue is empty");
            return null;
        }
        return front.getData();
    }

    public double getTotalValue() {
        double sum = 0;
        OrderNode cur = front;
        while (cur != null) {
            sum += cur.getData().getTotal();
            cur = cur.getNext();
        }
        return sum;
    }
}
