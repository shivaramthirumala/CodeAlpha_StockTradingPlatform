public class Stock {

    String name;
    double price;
    int quantity;

    public Stock(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void displayStock() {
        System.out.println("Stock: " + name);
        System.out.println("Price: ₹" + price);
        System.out.println("Available Quantity: " + quantity);
    }
}
