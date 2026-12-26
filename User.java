
public class User {

    private String userName;
    private double balance;
    private double totalInvestment;

    public User(String userName, double balance) {
        this.userName = userName;
        this.balance = balance;
        this.totalInvestment = 0;
    }

    public String getUserName() {
        return userName;
    }

    public double getBalance() {
        return balance;
    }

    public double getTotalInvestment() {
        return totalInvestment;
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Money added successfully!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public boolean deductMoney(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            totalInvestment += amount;
            return true;
        }
        return false;
    }

    public void receiveMoney(double amount, double originalCost) {
        if (amount > 0 && originalCost >= 0) {
            balance += amount;
            totalInvestment -= originalCost;

            if (totalInvestment < 0) {
                totalInvestment = 0;
            }
        }
    }

    public void displayAccount() {
        System.out.println("\n========== USER ACCOUNT ==========");
        System.out.println("User Name: " + userName);
        System.out.printf("Available Balance: Rs. %.2f%n", balance);
        System.out.printf("Total Investment: Rs. %.2f%n", totalInvestment);
        System.out.println("==================================");
    }
}
