public class Dessert extends MenuItem implements Discountable {

    public Dessert(String code, String name, double price, int stock) {
        super(code, name, price, stock);
    }

    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-5s %-18s PHP %7.2f  Stock: %-3d  [Dessert]%n",
                getCode(), getName(), getPrice(), getStock());
    }

    // PWD discount: 20%
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.20;
    }
}
