class FoodItem {
    private int itemId;
    private String itemName;
    private double price;
    private int quantity;

    FoodItem(int itemId, String itemName, double price, int quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateAmount() {
        return price * quantity;
    }

    void displayItemDetails() {
        System.out.println("Item ID    : " + itemId);
        System.out.println("Item Name  : " + itemName);
        System.out.println("Price      : " + formatAmount(price));
        System.out.println("Quantity   : " + quantity);
        System.out.println("Amount     : " + formatAmount(calculateAmount()));
        System.out.println();
    }

    private String formatAmount(double amount) {
        if (amount == (long) amount) {
            return String.valueOf((long) amount);
        }
        return String.valueOf(amount);
    }
}

class Customer {
    private int customerId;
    private String customerName;
    private String mobileNumber;

    Customer(int customerId, String customerName, String mobileNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
    }

    void displayCustomerDetails() {
        System.out.println("Customer ID     : " + customerId);
        System.out.println("Customer Name   : " + customerName);
        System.out.println("Mobile Number   : " + mobileNumber);
        System.out.println();
    }
}

public class OnlineFoodDeliverySystem {
    public static void main(String[] args) {
        Customer customer1 = new Customer(101, "Rahul Sharma", "9876543210");
        Customer customer2 = new Customer(102, "Priya Mehta", "9123456780");

        FoodItem item1 = new FoodItem(1, "Burger", 120, 2);
        FoodItem item2 = new FoodItem(2, "Pizza", 300, 1);
        FoodItem item3 = new FoodItem(3, "French Fries", 80, 1);
        FoodItem item4 = new FoodItem(4, "Cold Drink", 50, 2);

        FoodItem[] orderItems = {item1, item2, item3, item4};

        System.out.println("----- Customer Details -----");
        customer1.displayCustomerDetails();

        System.out.println("----- Other Registered Customer -----");
        customer2.displayCustomerDetails();

        System.out.println("----- Order Summary -----");
        double totalBill = 0;

        for (FoodItem item : orderItems) {
            item.displayItemDetails();
            totalBill += item.calculateAmount();
        }

        System.out.println("---------------------------");
        System.out.println("Total Bill : " + formatAmount(totalBill));
        System.out.println("---------------------------");
    }

    private static String formatAmount(double amount) {
        if (amount == (long) amount) {
            return String.valueOf((long) amount);
        }
        return String.valueOf(amount);
    }
}
