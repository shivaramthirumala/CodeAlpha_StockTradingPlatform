
import java.util.*;
import java.io.*;

class Stock {
    String name;
    double price;
    int quantity;

    Stock(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void displayStock() {
        System.out.println("Stock: " + name);
        System.out.println("Price: Rs." + price);
        System.out.println("Available Quantity: " + quantity);
    }
}

class User {
    String name;
    double balance;

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void displayUser() {
        System.out.println("User: " + name);
        System.out.println("Balance: Rs." + balance);
    }
}

class Transaction {
    String stockName, type;
    int quantity;
    double price, total;

    Transaction(String stockName, String type, int quantity, double price) {
        this.stockName = stockName;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        total = quantity * price;
    }

    void displayTransaction() {
        System.out.println(stockName + " | " + type +
                " | Quantity: " + quantity +
                " | Price: Rs." + price +
                " | Total: Rs." + total);
    }
}

class TradingPlatform {

    ArrayList<Stock> stocks = new ArrayList<>();
    ArrayList<Stock> portfolio = new ArrayList<>();
    ArrayList<Transaction> transactions = new ArrayList<>();

    User user;

    TradingPlatform(User user) {
        this.user = user;

        stocks.add(new Stock("TCS", 3500, 100));
        stocks.add(new Stock("Infosys", 1800, 100));
        stocks.add(new Stock("Reliance", 2500, 100));
        stocks.add(new Stock("Wipro", 500, 100));

        loadData();
    }

    Stock findStock(String name) {
        for (Stock s : stocks) {
            if (s.name.equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    void displayStocks() {
        System.out.println("\n===== AVAILABLE STOCKS =====");

        for (Stock s : stocks) {
            s.displayStock();
            System.out.println("----------------");
        }
    }

    void buyStock(String name, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        Stock s = findStock(name);

        if (s == null) {
            System.out.println("Stock not found!");
            return;
        }

        double cost = s.price * quantity;

        if (s.quantity >= quantity && user.balance >= cost) {
            user.balance -= cost;
            s.quantity -= quantity;

            portfolio.add(new Stock(s.name, s.price, quantity));

            transactions.add(
                new Transaction(s.name, "BUY", quantity, s.price)
            );

            saveData();
            System.out.println("Stock purchased successfully!");
        } else {
            System.out.println("Insufficient balance or stock quantity!");
        }
    }

    void sellStock(String name, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        Stock marketStock = findStock(name);

        if (marketStock == null) {
            System.out.println("Stock not found!");
            return;
        }

        int total = 0;

        for (Stock s : portfolio) {
            if (s.name.equalsIgnoreCase(name)) {
                total += s.quantity;
            }
        }

        if (total < quantity) {
            System.out.println("Not enough stocks to sell!");
            return;
        }

        double sellingPrice = marketStock.price;
        double amount = sellingPrice * quantity;

        int remaining = quantity;

        for (Stock s : portfolio) {
            if (s.name.equalsIgnoreCase(name) && remaining > 0) {
                int sold = Math.min(remaining, s.quantity);
                s.quantity -= sold;
                remaining -= sold;
            }
        }

        portfolio.removeIf(s -> s.quantity == 0);

        user.balance += amount;

        transactions.add(
            new Transaction(name, "SELL", quantity, sellingPrice)
        );

        saveData();

        System.out.println("Stock sold successfully!");
        System.out.println("Selling Price: Rs." + sellingPrice);
        System.out.println("Amount Received: Rs." + amount);
    }

    void viewPortfolio() {
        System.out.println("\n===== YOUR PORTFOLIO =====");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased yet.");
        }

        for (Stock s : portfolio) {
            s.displayStock();
            System.out.println("----------------");
        }

        System.out.println("Available Balance: Rs." + user.balance);
    }

    void viewTransactionHistory() {
        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }

    void calculateProfitLoss() {
        double totalBuy = 0;
        double totalSell = 0;

        for (Transaction t : transactions) {
            if (t.type.equals("BUY")) {
                totalBuy += t.total;
            } else if (t.type.equals("SELL")) {
                totalSell += t.total;
            }
        }

        double result = totalSell - totalBuy;

        System.out.println("\n===== PROFIT AND LOSS =====");
        System.out.println("Total Purchase Value: Rs." + totalBuy);
        System.out.println("Total Selling Value: Rs." + totalSell);

        if (result > 0) {
            System.out.println("Profit: Rs." + result);
        } else if (result < 0) {
            System.out.println("Loss: Rs." + Math.abs(result));
        } else {
            System.out.println("No Profit No Loss");
        }

        System.out.println("Note: This is a simple cash-flow comparison.");
    }

    void updateStockPrice(String name, double newPrice) {
        if (newPrice <= 0) {
            System.out.println("Invalid price!");
            return;
        }

        Stock s = findStock(name);

        if (s == null) {
            System.out.println("Stock not found!");
            return;
        }

        s.price = newPrice;
        saveData();

        System.out.println("Stock price updated successfully!");
    }

    void saveData() {
        try {
            PrintWriter pw = new PrintWriter("trading_data.txt");

            pw.println("BALANCE," + user.balance);

            for (Stock s : stocks) {
                pw.println("MARKET," + s.name + "," + s.price + "," + s.quantity);
            }

            for (Stock s : portfolio) {
                pw.println("PORTFOLIO," + s.name + "," + s.price + "," + s.quantity);
            }

            for (Transaction t : transactions) {
                pw.println("TRANSACTION," + t.stockName + "," + t.type +
                        "," + t.quantity + "," + t.price);
            }

            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    void loadData() {
        File file = new File("trading_data.txt");

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data[0].equals("BALANCE")) {
                    user.balance = Double.parseDouble(data[1]);
                } else if (data[0].equals("MARKET")) {
                    Stock s = findStock(data[1]);

                    if (s != null) {
                        s.price = Double.parseDouble(data[2]);
                        s.quantity = Integer.parseInt(data[3]);
                    }
                } else if (data[0].equals("PORTFOLIO")) {
                    portfolio.add(new Stock(data[1],
                            Double.parseDouble(data[2]),
                            Integer.parseInt(data[3])));
                } else if (data[0].equals("TRANSACTION")) {
                    transactions.add(new Transaction(data[1], data[2],
                            Integer.parseInt(data[3]),
                            Double.parseDouble(data[4])));
                }
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        User user = new User("Shiva", 100000);
        TradingPlatform platform = new TradingPlatform(user);

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Profit and Loss");
            System.out.println("8. Exit");
            System.out.println("9. Update Stock Price");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    platform.displayStocks();
                    break;

                case 2:
                    System.out.print("Enter stock name: ");
                    String buyName = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int buyQuantity = sc.nextInt();
                    platform.buyStock(buyName, buyQuantity);
                    break;

                case 3:
                    System.out.print("Enter stock name: ");
                    String sellName = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int sellQuantity = sc.nextInt();
                    platform.sellStock(sellName, sellQuantity);
                    break;

                case 4:
                    platform.viewPortfolio();
                    break;

                case 5:
                    user.displayUser();
                    break;

                case 6:
                    platform.viewTransactionHistory();
                    break;

                case 7:
                    platform.calculateProfitLoss();
                    break;

                case 8:
                    platform.saveData();
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                case 9:
                    System.out.print("Enter stock name: ");
                    String stockName = sc.nextLine();
                    System.out.print("Enter new price: ");
                    double newPrice = sc.nextDouble();
                    platform.updateStockPrice(stockName, newPrice);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
