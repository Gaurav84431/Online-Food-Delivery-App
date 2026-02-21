import java.util.Scanner;

class Order {
    protected int orderId;
    protected double baseAmount;
    protected static double deliveryCharge = 40;

    public Order(int orderId, double baseAmount) {
        this.orderId = orderId;
        this.baseAmount = baseAmount;
    }

    public double calculateBill() {
        return baseAmount + deliveryCharge;
    }
}

class RegularOrder extends Order {

    public RegularOrder(int orderId, double baseAmount) {
        super(orderId, baseAmount);
    }

    @Override
    public double calculateBill() {
        return baseAmount + deliveryCharge;
    }
}

class PremiumOrder extends Order {

    public PremiumOrder(int orderId, double baseAmount) {
        super(orderId, baseAmount);
    }

    @Override
    public double calculateBill() {
        double discount = baseAmount * 0.20;
        return (baseAmount - discount) + deliveryCharge;
    }
}

public class FoodDeliveryApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Order ID:");
        int id = sc.nextInt();

        System.out.println("Enter Base Amount:");
        double amount = sc.nextDouble();

        System.out.println("Select Order Type:");
        System.out.println("1. Regular Order");
        System.out.println("2. Premium Order");
        int choice = sc.nextInt();

        Order order;

        if (choice == 1) {
            order = new RegularOrder(id, amount);
        } else {
            order = new PremiumOrder(id, amount);
        }

        System.out.println("Final Bill: " + order.calculateBill());

        sc.close();
    }
}