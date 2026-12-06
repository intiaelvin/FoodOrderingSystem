public class Meal extends MenuItem implements Discountable {

    private boolean withRice;

    public Meal(String code, String name, double price, int stock, boolean withRice) {
        super(code, name, price, stock);
        this.withRice = withRice;
    }

    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    @Override
    public void displayInfo() {
        String rice = withRice ? "with rice" : "no rice";
        System.out.printf("%-5s %-18s PHP %7.2f  Stock: %-3d  [Meal, %s]%n",
                getCode(), getName(), getPrice(), getStock(), rice);
    }

    
    @Override
    public double applyDiscount(double amount) {
        if (amount >= 300) {
            return amount * 0.10;
        }
        return 0;
    }
}