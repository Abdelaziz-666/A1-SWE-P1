public class Activity {
    

    private int id;
    private String name; 
    private double price;

    public Activity(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayActivity() {
        System.out.println("Activity ID: " + id + " | Name: " + name + " | Price: " + price + " EGP");
    }
}