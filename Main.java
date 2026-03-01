import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GymSystem gymSystem = new GymSystem(); 

        while (true) {
            System.out.println("\n=================================");
            System.out.println("   Welcome to Gym Management System   ");
            System.out.println("=================================");
            System.out.println("1. Login");
            System.out.println("2. Register ");
            System.out.println("3. Exit System");
            System.out.print("Choose an option: ");
            
            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a NUMBER.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter Username: ");
                String username = scanner.nextLine();
                System.out.print("Enter Password: ");
                String password = scanner.nextLine();

                User loggedInUser = gymSystem.login(username, password);

                if (loggedInUser == null) {
                    System.out.println(" Invalid Username or Password!");
                } else {
                    System.out.println("\n Login Successful! Welcome, " + loggedInUser.getUsername());
                    
                    if (loggedInUser instanceof Admin) {
                        adminMenu(scanner, gymSystem);
                    } else if (loggedInUser instanceof CustomerService) {
                        csMenu(scanner, gymSystem);
                    } else if (loggedInUser instanceof Client) {
                        clientMenu(scanner, gymSystem, (Client) loggedInUser);
                    }
                }

            } else if (choice == 2) {
                try {
                    System.out.print("Enter New Username: ");
                    String username = scanner.nextLine();
                    System.out.print("Enter New Password: ");
                    String password = scanner.nextLine();
                    System.out.print("Enter Initial Balance (EGP): ");
                    double balance = Double.parseDouble(scanner.nextLine());
                    
                    gymSystem.registerClient(username, password, balance);
                } catch (NumberFormatException e) {
                    System.out.println(" Error: Balance must be a NUMBER!");
                }

            } else if (choice == 3) {
                System.out.println(" Goodbye! Shutting down system...");
                break; 
            } else {
                System.out.println(" Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void adminMenu(Scanner scanner, GymSystem gymSystem) {
        while (true) {
            System.out.println("\n--- Admin Dashboard ---");
            System.out.println("1. Add New Activity");
            System.out.println("2. Add Staff (Admin / CS)");
            System.out.println("3. View All Activities");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            
            int choice = -1;
            try { choice = Integer.parseInt(scanner.nextLine()); } 
            catch (Exception e) { System.out.println(" Please enter a number."); continue; }

            if (choice == 1) {
                try {
                    System.out.print("Activity Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Price: ");
                    double price = Double.parseDouble(scanner.nextLine());
                    gymSystem.addActivity(name, price);
                } catch (NumberFormatException e) {
                    System.out.println(" Error: Price must be a NUMBER!");
                }
            } else if (choice == 2) {
                System.out.print("Role (admin / cs): ");
                String role = scanner.nextLine();
                System.out.print("Username: ");
                String user = scanner.nextLine();
                System.out.print("Password: ");
                String pass = scanner.nextLine();
                gymSystem.addStaff(role, user, pass);
            } else if (choice == 3) {
                gymSystem.showAllActivities();
            } else if (choice == 4) {
                System.out.println("Logging out...");
                break; 
            }
        }
    }

    private static void csMenu(Scanner scanner, GymSystem gymSystem) {
        while (true) {
            System.out.println("\n--- Customer Service Dashboard ---");
            System.out.println("1. View All Clients");
            System.out.println("2. View All Messages");
            System.out.println("3. Reply to a Message");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            
            int choice = -1;
            try { choice = Integer.parseInt(scanner.nextLine()); } 
            catch (Exception e) { System.out.println(" Please enter a number."); continue; }

            if (choice == 1) {
                gymSystem.viewAllClients();
            } else if (choice == 2) {
                gymSystem.viewAllMessages();
            } else if (choice == 3) {
                try {
                    System.out.print("Enter Message ID to reply: ");
                    int msgId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Type your reply: ");
                    String reply = scanner.nextLine();
                    gymSystem.replyToMessage(msgId, reply);
                } catch (NumberFormatException e) {
                    System.out.println(" Error: Message ID must be a NUMBER!");
                }
            } else if (choice == 4) {
                System.out.println("Logging out...");
                break;
            }
        }
    }

    private static void clientMenu(Scanner scanner, GymSystem gymSystem, Client client) {
        while (true) {
            System.out.println("\n---  Client Dashboard ---");
            System.out.println("Balance: " + client.getBalance() + " EGP");
            System.out.println("1. View Available Activities");
            System.out.println("2. Subscribe to Activity");
            System.out.println("3. View My Subscriptions");
            System.out.println("4. Send Message to CS");
            System.out.println("5. Logout");
            System.out.print("Choose: ");
            
            int choice = -1;
            try { choice = Integer.parseInt(scanner.nextLine()); } 
            catch (Exception e) { System.out.println(" Please enter a number."); continue; }

            if (choice == 1) {
                gymSystem.showAllActivities();
            } else if (choice == 2) {
                gymSystem.showAllActivities();
                try {
                    System.out.print("\nEnter Activity ID to subscribe: ");
                    int actId = Integer.parseInt(scanner.nextLine());
                    gymSystem.subscribeToActivity(client, actId);
                } catch (NumberFormatException e) {
                    System.out.println(" Error: You must enter the Activity ID (a NUMBER), not the name!");
                }
            } else if (choice == 3) {
                System.out.println("\n--- My Subscriptions ---");
                if (client.getSubscriptions().isEmpty()) {
                    System.out.println("You have no active subscriptions.");
                } else {
                    for (Activity a : client.getSubscriptions()) {
                        a.displayActivity();
                    }
                }
            } else if (choice == 4) {
                System.out.print("Type your message/complaint: ");
                String msg = scanner.nextLine();
                gymSystem.sendMessage(client, msg);
            } else if (choice == 5) {
                System.out.println("Logging out...");
                break;
            }
        }
    }
}