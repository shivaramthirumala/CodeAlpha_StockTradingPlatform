public class User {

    String name;
    double balance;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void displayUser() {
        System.out.println("User: " + name);
        System.out.println("Balance: ₹" + balance);
    }
}
