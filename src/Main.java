
import java.util.Scanner;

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
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
