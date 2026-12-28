
import java.util.ArrayList;
import java.io.*;

public class TradingPlatform {

    ArrayList<Stock> stocks = new ArrayList<>();
    ArrayList<Stock> portfolio = new ArrayList<>();
    ArrayList<Transaction> transactions = new ArrayList<>();

    User user;

    public TradingPlatform(User user) {

        this.user = user;

        stocks.add(new Stock("TCS", 3500, 100));
        stocks.add(new Stock("Infosys", 1800, 100));
        stocks.add(new Stock("Reliance", 2500, 100));
        stocks.add(new Stock("Wipro", 500, 100));

        loadData();
    }

    public void displayStocks() {

        System.out.println("\nAvailable Stocks:");

        for (Stock s : stocks) {
            s.displayStock();
            System.out.println("----------------");
        }
    }

    public void buyStock(String name, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        for (Stock s : stocks) {

            if (s.name.equalsIgnoreCase(name)) {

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

                return;
            }
        }

        System.out.println("Stock not found!");
    }

    public void sellStock(String name, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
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

        for (Stock s : portfolio) {

            if (s.name.equalsIgnoreCase(name)) {

                int sold = Math.min(quantity, s.quantity);

                user.balance += sold * s.price;

                transactions.add(
                    new Transaction(s.name, "SELL", sold, s.price)
                );

                s.quantity -= sold;
                quantity -= sold;

                if (quantity == 0) {
                    break;
                }
            }
        }

        portfolio.removeIf(s -> s.quantity == 0);

        saveData();

        System.out.println("Stock sold successfully!");
    }

    public void viewPortfolio() {

        System.out.println("\nYour Portfolio:");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased yet.");
        }

        for (Stock s : portfolio) {
            s.displayStock();
            System.out.println("----------------");
        }

        System.out.println("Available Balance: Rs." + user.balance);
    }

    public void viewTransactionHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }

    public void calculateProfitLoss() {

        double totalBuy = 0;
        double totalSell = 0;

        for (Transaction t : transactions) {

            if (t.type.equals("BUY")) {
                totalBuy += t.total;
            }

            if (t.type.equals("SELL")) {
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
    }

    public void saveData() {

        try {
            PrintWriter pw = new PrintWriter("trading_data.txt");

            pw.println(user.balance);

            for (Stock s : portfolio) {
                pw.println("STOCK," + s.name + "," + s.price + "," + s.quantity);
            }

            for (Transaction t : transactions) {
                pw.println("TRANSACTION," + t.stockName + "," + t.type
                        + "," + t.quantity + "," + t.price);
            }

            pw.close();

        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    public void loadData() {

        File file = new File("trading_data.txt");

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));

            String line = br.readLine();

            if (line != null) {
                user.balance = Double.parseDouble(line);
            }

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data[0].equals("STOCK")) {

                    portfolio.add(new Stock(
                        data[1],
                        Double.parseDouble(data[2]),
                        Integer.parseInt(data[3])
                    ));

                } else if (data[0].equals("TRANSACTION")) {

                    transactions.add(new Transaction(
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Double.parseDouble(data[4])
                    ));
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }
}
