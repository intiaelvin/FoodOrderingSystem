public class Meal extends MenuItem implements Discountable {

    private boolean withRice;
    private String drink; // drink nga apil sa meal

    public Meal(String code, String name, double price, int stock,
                boolean withRice, String drink) {
        super(code, name, price, stock);
        this.withRice = withRice;
        this.drink = drink;
    }

    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    @Override
    public void displayInfo() {
        String rice = withRice ? "with rice" : "no rice";
        System.out.printf("%-5s %-18s PHP %7.2f  Stock: %-3d  [Meal, %s, + %s]%n",
                getCode(), getName(), getPrice(), getStock(), rice, drink);
    }

    // PWD discount: 20%
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.20;
    }
}