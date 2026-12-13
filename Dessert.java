
public class Dessert extends MenuItem implements Discountable, Preparable {

    private int prepMinutes;    

    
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
        System.out.println(getCode() + "  " + getName() + "  PHP " + getPrice()
        + "  Stock: " + getStock() + "  [Dessert, " + prepMinutes + " min]");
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