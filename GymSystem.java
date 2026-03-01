import java.util.ArrayList;

public class GymSystem {
    private ArrayList<User> users;
    private ArrayList<Activity> activities;
    private ArrayList<Message> messages;

    private int userIdCounter = 1;
    private int activityIdCounter = 1;
    private int messageIdCounter = 1;

    public GymSystem() {
        users = new ArrayList<>();
        activities = new ArrayList<>();
        messages = new ArrayList<>();

        users.add(new Admin(userIdCounter++, "admin", "123"));

        activities.add(new Activity(activityIdCounter++, "Gym & Iron", 400));
        activities.add(new Activity(activityIdCounter++, "Swimming Pool", 600));
        activities.add(new Activity(activityIdCounter++, "Zumba Class", 300));
    }

    public User login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public void registerClient(String username, String password, double balance) {
        users.add(new Client(userIdCounter++, username, password, balance));
        System.out.println(" Client registered successfully! You can login now.");
    }

    public void showAllActivities() {
        System.out.println("\n--- Available Gym Activities ---");
        for (Activity a : activities) {
            a.displayActivity();
        }
    }

    public void addStaff(String role, String username, String password) {
        if (role.equalsIgnoreCase("admin")) {
            users.add(new Admin(userIdCounter++, username, password));
            System.out.println("New Admin added.");
        } else if (role.equalsIgnoreCase("cs")) {
            users.add(new CustomerService(userIdCounter++, username, password));
            System.out.println(" New Customer Service added.");
        } else {
            System.out.println(" Invalid role! Use 'admin' or 'cs'.");
        }
    }

    public void addActivity(String name, double price) {
        activities.add(new Activity(activityIdCounter++, name, price));
        System.out.println(" Activity added successfully.");
    }

    public void viewAllClients() {
        System.out.println("\n--- All Registered Clients ---");
        for (User u : users) {
            if (u instanceof Client) { 
                u.displayInfo();
            }
        }
    }

    public void viewAllMessages() {
        System.out.println("\n--- System Messages ---");
        if (messages.isEmpty()) {
            System.out.println("No messages yet.");
            return;
        }
        for (Message m : messages) {
            m.displayMessage();
        }
    }

    public void replyToMessage(int msgId, String replyText) {
        for (Message m : messages) {
            if (m.getId() == msgId) {
                m.setReply(replyText);
                System.out.println(" Reply sent successfully.");
                return;
            }
        }
        System.out.println(" Message ID not found.");
    }

    public void subscribeToActivity(Client client, int activityId) {
        for (Activity a : activities) {
            if (a.getId() == activityId) {
                if (client.getBalance() >= a.getPrice()) {
                    client.setBalance(client.getBalance() - a.getPrice()); 
                    client.addSubscription(a); 
                    System.out.println("Subscribed successfully to: " + a.getName());
                    System.out.println("Remaining Balance: " + client.getBalance() + " EGP");
                } else {
                    System.out.println(" Not enough balance! Please recharge.");
                }
                return;
            }
        }
        System.out.println(" Activity ID not found.");
    }

    public void sendMessage(Client client, String content) {
        messages.add(new Message(messageIdCounter++, client.getId(), content));
        System.out.println(" Message sent to Customer Service.");
    }
}