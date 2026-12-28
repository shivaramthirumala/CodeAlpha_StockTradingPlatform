
public class Transaction {

    String stockName;
    String type;
    int quantity;
    double price;
    double total;

    public Transaction(String stockName, String type,
                       int quantity, double price) {

        this.stockName = stockName;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.total = quantity * price;
    }

    public void displayTransaction() {

        System.out.println("Stock: " + stockName);
        System.out.println("Type: " + type);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs." + price);
        System.out.println("Total: Rs." + total);
        System.out.println("----------------------");
    }
}
