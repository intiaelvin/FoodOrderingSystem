import java.util.Scanner;

public class OrderingApp {

    static MenuItem[] menu = new MenuItem[6];
    static int[] orderQty = new int[6];          
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadMenu();

        int choice;
        do {
            showMainMenu();
            choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    viewMenu();
                    break;
                case 2:                           // NEW
                    placeOrder();
                    break;
                case 0:
                    System.out.println("Thank you! Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    static void loadMenu() {
        menu[0] = new Meal("M01", "Chicken Adobo", 75, 20, true);
        menu[1] = new Meal("M02", "Pork Sinigang", 85, 15, true);
        menu[2] = new Meal("M03", "Fried Chicken", 90, 10, false);
        menu[3] = new Drink("D01", "Iced Tea", 25, 30, "Regular");
        menu[4] = new Drink("D02", "Cola", 30, 20, "Regular");
        menu[5] = new Drink("D03", "Milk Tea", 45, 25, "Large");
    }

    static void showMainMenu() {
        System.out.println("\n===== CANTEEN ORDERING =====");
        System.out.println("[1] View menu");
        System.out.println("[2] Place order");     // NEW
        System.out.println("[0] Exit");
    }

    static void viewMenu() {
        System.out.println("\n----- MENU -----");
        for (MenuItem item : menu) {
            item.displayInfo();
        }
    }

    // NEW: finds the position of an item code, or -1 if not found
    static int findItem(String code) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

  
    static void placeOrder() {
        // start a fresh order: set every quantity to 0
        for (int i = 0; i < orderQty.length; i++) {
            orderQty[i] = 0;
        }

        viewMenu();

        while (true) {
            System.out.print("\nEnter item code (X to finish): ");
            String code = scanner.nextLine().trim();

            if (code.equalsIgnoreCase("X")) {
                break;
            }

            int index = findItem(code);
            if (index == -1) {
                System.out.println("Item code '" + code + "' does not exist.");
                continue;
            }

            int qty = readInt("Quantity: ");
            if (qty < 1) {
                System.out.println("Quantity must be a number of at least 1.");
                continue;
            }

            MenuItem item = menu[index];
            if (!item.hasEnoughStock(orderQty[index] + qty)) {
                System.out.println("Not enough stock. Only " + item.getStock()
                        + " left (you already have " + orderQty[index] + " in your order).");
                continue;
            }

            orderQty[index] += qty;
            System.out.println("Added " + qty + " x " + item.getName());
        }

                printReceipt();
    }

    
        static void printReceipt() {
        double subtotal = 0;
        double discount = 0;
        boolean empty = true;

        System.out.println("\n========== RECEIPT ==========");
        for (int i = 0; i < menu.length; i++) {
            if (orderQty[i] > 0) {
                empty = false;

                // Polymorphism: each item computes its own price
                double lineTotal = menu[i].computePrice(orderQty[i]);
                subtotal += lineTotal;
                System.out.printf("%-15s x %-3d PHP %9.2f%n",
                        menu[i].getName(), orderQty[i], lineTotal);

                // Interface: only Discountable items get a discount
                if (menu[i] instanceof Discountable) {
                    Discountable d = (Discountable) menu[i];
                    discount += d.applyDiscount(lineTotal);
                }
            }
        }

        if (empty) {
            System.out.println("No items ordered.");
            return;
        }

        double total = subtotal - discount;
        System.out.println("-----------------------------");
        System.out.printf("%-21s PHP %9.2f%n", "Subtotal", subtotal);
        System.out.printf("%-21s PHP %9.2f%n", "Discount", discount);
        System.out.printf("%-21s PHP %9.2f%n", "TOTAL", total);
        System.out.println("=============================");

        updateStock();
        System.out.println("Thank you! Stock has been updated.");
    }

        static void updateStock() {
        for (int i = 0; i < menu.length; i++) {
            if (orderQty[i] > 0) {
                menu[i].reduceStock(orderQty[i]);
            }
        }
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}