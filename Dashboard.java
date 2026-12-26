


import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Dashboard extends JFrame {

    private TradingSystem tradingSystem;
    private JTextArea outputArea;

    public Dashboard() {

        tradingSystem = new TradingSystem(
                new User("Arju", 100000)
        );

        setTitle("Smart Stock Trading Platform");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(new Color(18, 28, 45));

        JLabel heading = new JLabel(
                "SMART STOCK TRADING PLATFORM",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        add(heading, BorderLayout.NORTH);

        outputArea = new JTextArea();

        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setBackground(new Color(240, 244, 250));
        outputArea.setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        buttonPanel.setBackground(new Color(18, 28, 45));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        addButton(buttonPanel, "View Market", this::viewMarket);
        addButton(buttonPanel, "Buy Stocks", this::buyStocks);
        addButton(buttonPanel, "Sell Stocks", this::sellStocks);
        addButton(buttonPanel, "My Portfolio", this::viewPortfolio);
        addButton(buttonPanel, "Transaction History", this::viewTransactions);
        addButton(buttonPanel, "Account Balance", this::viewAccount);
        addButton(buttonPanel, "Add Money", this::addMoney);
        addButton(buttonPanel, "Exit", this::exitApplication);

        add(buttonPanel, BorderLayout.SOUTH);

        outputArea.setText(
                "Welcome to Smart Stock Trading Platform!\n\n" +
                "Select an option from the buttons below."
        );
    }

    private void addButton(JPanel panel, String name, Runnable action) {

        JButton button = new JButton(name);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(43, 112, 190));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        button.addActionListener(e -> action.run());

        panel.add(button);
    }

    private void showOutput(Runnable action) {

        PrintStream oldOutput = System.out;

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        System.setOut(new PrintStream(output));

        try {

            action.run();

        } finally {

            System.out.flush();
            System.setOut(oldOutput);
        }

        outputArea.setText(output.toString());
    }

    private void viewMarket() {
        showOutput(() -> tradingSystem.displayMarket());
    }

    private void viewPortfolio() {
        showOutput(() -> tradingSystem.displayPortfolio());
    }

    private void viewTransactions() {
        showOutput(() -> tradingSystem.displayTransactions());
    }

    private void viewAccount() {
        showOutput(() -> tradingSystem.displayAccount());
    }

    private void buyStocks() {

        String symbol = JOptionPane.showInputDialog(
                this, "Enter Stock Symbol:"
        );

        if (symbol == null || symbol.trim().isEmpty()) {
            return;
        }

        int quantity = getQuantity();

        if (quantity > 0) {
            showOutput(() ->
                    tradingSystem.buyStocks(symbol.trim(), quantity)
            );
        }
    }

    private void sellStocks() {

        String symbol = JOptionPane.showInputDialog(
                this, "Enter Stock Symbol:"
        );

        if (symbol == null || symbol.trim().isEmpty()) {
            return;
        }

        int quantity = getQuantity();

        if (quantity > 0) {
            showOutput(() ->
                    tradingSystem.sellStocks(symbol.trim(), quantity)
            );
        }
    }

    private int getQuantity() {

        String value = JOptionPane.showInputDialog(
                this, "Enter Quantity:"
        );

        if (value == null) {
            return 0;
        }

        try {

            int quantity = Integer.parseInt(value);

            if (quantity <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Quantity must be greater than zero!"
                );
                return 0;
            }

            return quantity;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid number!"
            );

            return 0;
        }
    }

    private void addMoney() {

        String value = JOptionPane.showInputDialog(
                this, "Enter amount to add:"
        );

        if (value == null) {
            return;
        }

        try {

            double amount = Double.parseDouble(value);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Enter a valid amount!"
                );
                return;
            }

            showOutput(() -> tradingSystem.addBalance(amount));

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid amount!"
            );
        }
    }

    private void exitApplication() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
