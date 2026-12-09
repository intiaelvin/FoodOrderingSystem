
public class Dessert extends MenuItem implements Discountable, Preparable {

    private int prepMinutes;    // preparation time per serving

    
    public Dessert(String code, String name, double price, int stock, int prepMinutes) {
        super(code, name, price, stock);
        this.prepMinutes = prepMinutes;
    }

    
    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    
    @Override
    public void displayInfo() {
        System.out.printf("%-5s %-18s PHP %7.2f  Stock: %-3d  [Dessert, %d min]%n",
                getCode(), getName(), getPrice(), getStock(), prepMinutes);
    }

    
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.20;
    }

    
    @Override
    public int getPrepMinutes() {
        return prepMinutes;
    }
}