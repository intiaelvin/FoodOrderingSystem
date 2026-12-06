public abstract class MenuItem {

    private String code;
    private String name;
    private double price;
    private int stock;

    public MenuItem(String code, String name, double price, int stock) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getCode()  { return code; }
    public String getName()  { return name; }
    public double getPrice() { return price; }
    public int getStock()    { return stock; }

    public boolean hasEnoughStock(int qty) {
        return qty > 0 && qty <= stock;
    }

    public void reduceStock(int qty) {
        stock -= qty;
    }

    public abstract double computePrice(int qty);
    public abstract void displayInfo();
}