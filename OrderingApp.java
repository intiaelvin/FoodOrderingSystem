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

    
    static void loadMenu() {
        menu[0] = new Meal("M01", "Chicken Adobo", 75, 20, true, "Iced Tea", 5);
        menu[1] = new Meal("M02", "Pork Sinigang", 85, 15, true, "Cola", 5);
        menu[2] = new Meal("M03", "Fried Chicken", 90, 10, false, "Iced Tea", 5);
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

    
    static void viewMenu() {
        System.out.println("\n----- MENU -----");
        for (MenuItem item : menu) {
            item.displayInfo();
        }
    }

    
    static int findItem(String code) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    
    static void placeOrder() {
       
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

        
        System.out.print("\nAre you a PWD? (yes/no): ");
        String answer = scanner.nextLine().trim();
        boolean isPwd = answer.equalsIgnoreCase("yes");

        printReceipt(isPwd);
    }

    
    static void printReceipt(boolean isPwd) {
        double subtotal = 0;
        double discount = 0;
        int waitMinutes = 0;      
        boolean empty = true;

        System.out.println("\n========== RECEIPT ==========");
        for (int i = 0; i < menu.length; i++) {
            if (orderQty[i] > 0) {
                empty = false;

                
                double lineTotal = menu[i].computePrice(orderQty[i]);
                subtotal += lineTotal;
                System.out.printf("%-15s x %-3d PHP %9.2f%n",
                        menu[i].getName(), orderQty[i], lineTotal);

                
                if (isPwd && menu[i] instanceof Discountable) {
                    Discountable d = (Discountable) menu[i];
                    discount += d.applyDiscount(lineTotal);
                }

                // Interface: add the
                 if (isPwd && menu[i] instanceof Discountable) {
                    Discountable d = (Discountable) menu[i];
                    discount += d.applyDiscount(lineTotal);
                }

                
                if (menu[i] instanceof Preparable) {
                    Preparable p = (Preparable) menu[i];
                    waitMinutes += p.getPrepMinutes() * orderQty[i];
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

    
    static void updateStock() {
        for (int i = 0; i < menu.length; i++) {
            if (orderQty[i] > 0) {
                menu[i].reduceStock(orderQty[i]);
            }
        }
    }

    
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

    
    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}