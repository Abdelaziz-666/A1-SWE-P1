public class Admin extends User {

    public Admin(int id, String username, String password) {
        super(id, username, password);
    }

    @Override
    public void displayInfo() {
        System.out.print("[Role: Admin] ");
        super.displayInfo(); 
    }


}