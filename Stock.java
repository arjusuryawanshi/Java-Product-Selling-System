
public class Stock {

    private String stockName;
    private String symbol;
    private double price;
    private int availableQuantity;

    public Stock(String stockName, String symbol,
                 double price, int availableQuantity) {

        this.stockName = stockName;
        this.symbol = symbol;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    public String getStockName() {
        return stockName;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void updatePrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public void buyStock(int quantity) {
        if (quantity > 0 && quantity <= availableQuantity) {
            availableQuantity -= quantity;
        }
    }

    public void addStock(int quantity) {
        if (quantity > 0) {
            availableQuantity += quantity;
        }
    }

    public void displayStock() {
        System.out.println("\nStock Name: " + stockName);
        System.out.println("Symbol: " + symbol);
        System.out.println("Price: Rs. " + price);
        System.out.println("Available Quantity: " + availableQuantity);
        System.out.println("-----------------------------");
    }
}
