import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ResturantOrderSystem system = new ResturantOrderSystem();

        while (true) {
            System.out.println("\n1) Add order");
            System.out.println("2) Process next order");
            System.out.println("3) Total price of queue");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                System.out.print("Customer name: ");
                Order order = new Order(sc.nextLine());
                String more;
                do {
                    System.out.print("Food name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());
                    order.addItem(new FoodItem(name, price), qty);
                    System.out.print("Add another item? (y/n): ");
                    more = sc.nextLine();
                } while (more.equals("y"));
                system.addNewOrder(order);
            } else if (choice.equals("2")) {
                system.processNextOrder();
            } else if (choice.equals("3")) {
                System.out.println("Total: " + system.getTotalPrice());
            } else if (choice.equals("0")) {
                break;
            }
        }
    }
}