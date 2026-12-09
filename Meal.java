
public class Meal extends MenuItem implements Discountable, Preparable {

    private boolean withRice;
    private String drink;       
    private int prepMinutes;   

    
    public Meal(String code, String name, double price, int stock,
                boolean withRice, String drink, int prepMinutes) {
        super(code, name, price, stock);
        this.withRice = withRice;
        this.drink = drink;
        this.prepMinutes = prepMinutes;
    }

    
    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    @Override
    public void displayInfo() {
        String rice = withRice ? "with rice" : "no rice";
        System.out.printf("%-5s %-18s PHP %7.2f  Stock: %-3d  [Meal, %s, + %s, %d min]%n",
                getCode(), getName(), getPrice(), getStock(), rice, drink, prepMinutes);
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