
import java.util.ArrayList;

public class TradingSystem {

    private ArrayList<Stock> marketStocks;
    private ArrayList<Stock> portfolioStocks;
    private ArrayList<Integer> portfolioQuantities;
    private ArrayList<Double> purchasePrices;
    private ArrayList<Transaction> transactions;

    private User user;

    public TradingSystem(User user) {

        this.user = user;

        marketStocks = new ArrayList<>();
        portfolioStocks = new ArrayList<>();
        portfolioQuantities = new ArrayList<>();
        purchasePrices = new ArrayList<>();
        transactions = new ArrayList<>();

        loadMarketStocks();
    }

    private void loadMarketStocks() {

        marketStocks.add(new Stock("Reliance Industries", "RELIANCE", 1250, 100));
        marketStocks.add(new Stock("Tata Consultancy", "TCS", 3500, 100));
        marketStocks.add(new Stock("Infosys Limited", "INFY", 1800, 100));
        marketStocks.add(new Stock("HDFC Bank", "HDFCBANK", 1650, 100));
        marketStocks.add(new Stock("Wipro Limited", "WIPRO", 550, 100));
    }

    private Stock findStock(String symbol) {

        for (Stock stock : marketStocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    public void displayMarket() {

        System.out.println("\n========== STOCK MARKET ==========");

        for (Stock stock : marketStocks) {
            stock.displayStock();
        }
    }

    public void buyStocks(String symbol, int quantity) {

        Stock stock = findStock(symbol);

        if (stock == null || quantity <= 0) {
            System.out.println("Invalid stock or quantity!");
            return;
        }

        if (quantity > stock.getAvailableQuantity()) {
            System.out.println("Not enough stocks available!");
            return;
        }

        double totalCost = stock.getPrice() * quantity;

        if (!user.deductMoney(totalCost)) {
            System.out.println("Insufficient balance!");
            return;
        }

        stock.buyStock(quantity);

        int index = -1;

        for (int i = 0; i < portfolioStocks.size(); i++) {

            if (portfolioStocks.get(i).getSymbol()
                    .equalsIgnoreCase(symbol)) {

                index = i;
                break;
            }
        }

        if (index == -1) {

            portfolioStocks.add(stock);
            portfolioQuantities.add(quantity);
            purchasePrices.add(stock.getPrice());

        } else {

            int oldQuantity = portfolioQuantities.get(index);

            double oldCost =
                    purchasePrices.get(index) * oldQuantity;

            int newQuantity = oldQuantity + quantity;

            portfolioQuantities.set(index, newQuantity);

            purchasePrices.set(index,
                    (oldCost + totalCost) / newQuantity);
        }

        transactions.add(new Transaction(
                stock.getStockName(),
                stock.getSymbol(),
                "BUY",
                quantity,
                stock.getPrice()
        ));

        System.out.println("Stock purchased successfully!");
    }

    public void sellStocks(String symbol, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int index = -1;

        for (int i = 0; i < portfolioStocks.size(); i++) {

            if (portfolioStocks.get(i).getSymbol()
                    .equalsIgnoreCase(symbol)) {

                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Stock not found in portfolio!");
            return;
        }

        int ownedQuantity = portfolioQuantities.get(index);

        if (quantity > ownedQuantity) {
            System.out.println("Insufficient shares!");
            return;
        }

        Stock stock = portfolioStocks.get(index);

        double sellingPrice = stock.getPrice() * quantity;

        double originalCost =
                purchasePrices.get(index) * quantity;

        user.receiveMoney(sellingPrice, originalCost);

        stock.addStock(quantity);

        int remaining = ownedQuantity - quantity;

        if (remaining == 0) {

            portfolioStocks.remove(index);
            portfolioQuantities.remove(index);
            purchasePrices.remove(index);

        } else {

            portfolioQuantities.set(index, remaining);
        }

        transactions.add(new Transaction(
                stock.getStockName(),
                stock.getSymbol(),
                "SELL",
                quantity,
                stock.getPrice()
        ));

        System.out.println("Stock sold successfully!");

        System.out.printf("Realized Profit/Loss: Rs. %.2f%n",
                sellingPrice - originalCost);
    }

    public void displayPortfolio() {

        System.out.println("\n========== MY PORTFOLIO ==========");

        if (portfolioStocks.isEmpty()) {
            System.out.println("Your portfolio is empty.");
            return;
        }

        double totalValue = 0;
        double totalInvestment = 0;

        for (int i = 0; i < portfolioStocks.size(); i++) {

            Stock stock = portfolioStocks.get(i);

            int quantity = portfolioQuantities.get(i);

            double value = stock.getPrice() * quantity;

            double investment =
                    purchasePrices.get(i) * quantity;

            totalValue += value;
            totalInvestment += investment;

            System.out.println("\nStock: " + stock.getStockName());
            System.out.println("Symbol: " + stock.getSymbol());
            System.out.println("Quantity: " + quantity);

            System.out.printf("Current Value: Rs. %.2f%n", value);

            System.out.printf("Investment: Rs. %.2f%n", investment);

            System.out.printf("Profit/Loss: Rs. %.2f%n",
                    value - investment);
        }

        System.out.println("----------------------------------");

        System.out.printf("Total Portfolio Value: Rs. %.2f%n",
                totalValue);

        System.out.printf("Total Investment: Rs. %.2f%n",
                totalInvestment);

        System.out.printf("Overall Profit/Loss: Rs. %.2f%n",
                totalValue - totalInvestment);
    }

    public void displayTransactions() {

        System.out.println("\n======= TRANSACTION HISTORY =======");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }

    public void displayAccount() {
        user.displayAccount();
    }

    public void addBalance(double amount) {
        user.addMoney(amount);
    }
}
