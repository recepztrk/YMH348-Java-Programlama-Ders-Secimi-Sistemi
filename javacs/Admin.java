package javacs;

public class Admin extends User {
    // Admin nesnesi oluşturucu
    public Admin(String name) {
        super(name);
    }

    // Admin panelini açar
    @Override
    public void showMenu() {
        new AdminPanel(this).setVisible(true);
    }
}