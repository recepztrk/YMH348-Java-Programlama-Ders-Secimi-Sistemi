package javacs;

// Kullanıcıların temel özelliklerini tutan soyut sınıf
public abstract class User {
    protected String name;

    // Kullanıcı nesnesi oluşturucu
    public User(String name) {
        this.name = name;
    }

    // Kullanıcı adını döndürür
    public String getName() {
        return name;
    }

    // Kullanıcıya özel menüyü açacak soyut metot
    public abstract void showMenu();
}