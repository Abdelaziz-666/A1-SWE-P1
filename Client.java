import java.util.ArrayList;

public class Client extends User {

    private double balance; 
    private ArrayList<Activity> subscriptions;

    public Client(int id, String username, String password, double balance) {
        super(id, username, password); 
        this.balance = balance;
        this.subscriptions = new ArrayList<>(); 
    }

   
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public ArrayList<Activity> getSubscriptions() {
        return subscriptions;
    }

    public void addSubscription(Activity activity) {
        subscriptions.add(activity);
    }

    public void removeSubscription(Activity activity) {
        subscriptions.remove(activity);
    }

    @Override
    public void displayInfo() {
        System.out.print("[Role: Client] ");
        super.displayInfo(); 
        System.out.println(" | Balance: " + balance + " EGP");
    }
}