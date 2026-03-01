public class CustomerService extends User {

    public CustomerService(int id, String username, String password) {
        super(id, username, password);
    }

    @Override
    public void displayInfo() {
        System.out.print("[Role: Customer Service] ");
        super.displayInfo();
    }
}