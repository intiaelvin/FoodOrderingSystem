import java.util.Scanner;

public class OrderingApp {

    static MenuItem[] menu = new MenuItem[6];
    static int[] orderQty = new int[6];          // quantity ordered per menu item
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
                case 2:
                    placeOrder();
                    break;
                case 0:
                    System.out.println("Thank you for Ordering!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // Creates the menu items (last number = preparation minutes per serving)
    static void loadMenu() {
        menu[0] = new Meal("M01", "Chicken Adobo", 75, 20, true, "Iced Tea", 15);
        menu[1] = new Meal("M02", "Pork Sinigang", 85, 15, true, "Cola", 20);
        menu[2] = new Meal("M03", "Fried Chicken", 90, 10, false, "Iced Tea", 15);
        menu[3] = new Dessert("S01", "Leche Flan", 35, 30, 5);
        menu[4] = new Dessert("S02", "Halo-Halo", 50, 20, 5);
        menu[5] = new Dessert("S03", "Turon", 25, 25, 5);
    }

    static void showMainMenu() {
        System.out.println("\n===== CANTEEN ORDERING =====");
        System.out.println("[1] View menu");
        System.out.println("[2] Place order");
        System.out.println("[0] Exit");
    }

    // Shows every item on the menu
    static void viewMenu() {
        System.out.println("\n----- MENU -----");
        for (MenuItem item : menu) {
            item.displayInfo();
        }
    }

    // Returns the index of the item with the given code, or -1 if not found
    static int findItem(String code) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    // Takes the customer's order, asks if PWD, then prints the receipt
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

        // Only PWDs get a discount
        System.out.print("\nAre you a PWD? (yes/no): ");
        String answer = scanner.nextLine().trim();
        boolean isPwd = answer.equalsIgnoreCase("yes");

        printReceipt(isPwd);
    }

    // Prints the receipt with subtotal, PWD discount, total, and waiting time
    static void printReceipt(boolean isPwd) {
        double subtotal = 0;
        double discount = 0;
        int waitMinutes = 0;      // waiting time = longest prep time in the order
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

                // Interface: only PWD customers get a discount
                if (isPwd && menu[i] instanceof Discountable) {
                    Discountable d = (Discountable) menu[i];
                    discount += d.applyDiscount(lineTotal);
                }

                // Interface: items are cooked at the same time,
                // so the wait is the longest prep time in the order
                if (menu[i] instanceof Preparable) {
                    Preparable p = (Preparable) menu[i];
                    if (p.getPrepMinutes() > waitMinutes) {
                        waitMinutes = p.getPrepMinutes();
                    }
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
        System.out.printf("%-21s PHP %9.2f%n", isPwd ? "PWD Discount (20%)" : "Discount", discount);
        System.out.printf("%-21s PHP %9.2f%n", "TOTAL", total);
        System.out.println("=============================");
        System.out.println("Estimated waiting time: " + formatTime(waitMinutes));

        updateStock();
        System.out.println("Thank you! Please wait for your order.");
    }

    // Reduces the stock of every item that was ordered
    static void updateStock() {
        for (int i = 0; i < menu.length; i++) {
            if (orderQty[i] > 0) {
                menu[i].reduceStock(orderQty[i]);
            }
        }
    }

    // Converts minutes to a friendly text, e.g. 75 -> "1 hour and 15 minutes"
    static String formatTime(int totalMinutes) {
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        if (hours == 0) {
            return minutes + " minutes";
        }

        String hourText = hours + (hours == 1 ? " hour" : " hours");
        if (minutes == 0) {
            return hourText;
        }
        return hourText + " and " + minutes + " minutes";
    }

    // Reads an integer from the user; returns -1 if the input is not a number
    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}