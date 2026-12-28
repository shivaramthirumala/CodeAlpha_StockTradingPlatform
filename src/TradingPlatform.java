import java.util.ArrayList;

public class TradingPlatform {

    ArrayList<Stock> stocks = new ArrayList<>();
    ArrayList<Stock> portfolio = new ArrayList<>();

    User user;

    public TradingPlatform(User user) {

        this.user = user;

        stocks.add(new Stock("TCS", 3500, 100));
        stocks.add(new Stock("Infosys", 1800, 100));
        stocks.add(new Stock("Reliance", 2500, 100));
        stocks.add(new Stock("Wipro", 500, 100));
    }

    public void displayStocks() {

        for (Stock s : stocks) {
            s.displayStock();
            System.out.println("----------------");
        }
    }

    public void buyStock(String name, int quantity) {

        for (Stock s : stocks) {

            if (s.name.equalsIgnoreCase(name)) {

                double cost = s.price * quantity;

                if (s.quantity >= quantity && user.balance >= cost) {

                    user.balance -= cost;
                    s.quantity -= quantity;

                    portfolio.add(new Stock(s.name, s.price, quantity));

                    System.out.println("Stock purchased successfully!");
                } else {
                    System.out.println("Insufficient balance or stock quantity!");
                }

                return;
            }
        }

        System.out.println("Stock not found!");
    }

    public void viewPortfolio() {

        System.out.println("Your Portfolio:");

        for (Stock s : portfolio) {
            s.displayStock();
            System.out.println("----------------");
        }

        System.out.println("Balance: ₹" + user.balance);
    }
}
