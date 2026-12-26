
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String stockName;
    private String symbol;
    private String transactionType;
    private int quantity;
    private double price;
    private double totalAmount;
    private String dateTime;

    public Transaction(String stockName, String symbol,
                       String transactionType,
                       int quantity, double price) {

        this.stockName = stockName;
        this.symbol = symbol;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.price = price;

        this.totalAmount = quantity * price;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.dateTime = LocalDateTime.now().format(formatter);
    }

    public void displayTransaction() {

        System.out.println("\nTransaction Type: " + transactionType);
        System.out.println("Stock Name: " + stockName);
        System.out.println("Symbol: " + symbol);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs. " + price);
        System.out.printf("Total Amount: Rs. %.2f%n", totalAmount);
        System.out.println("Date & Time: " + dateTime);
        System.out.println("--------------------------------");
    }
}
