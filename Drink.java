public class Drink extends MenuItem {

    private String size;

    public Drink(String code, String name, double price, int stock, String size) {
        super(code, name, price, stock);
        this.size = size;
    }

    @Override
    public double computePrice(int qty) {
        double total = getPrice() * qty;
        if (size.equalsIgnoreCase("Large")) {
            total += 10 * qty;          // Large cup surcharge
        }
        return total;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-5s %-18s PHP %7.2f  Stock: %-3d  [Drink, %s]%n",
                getCode(), getName(), getPrice(), getStock(), size);
    }
}