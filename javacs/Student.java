package javacs;

public class Student extends User {
    private LessonCart<Course> cart = new LessonCart<>();

    // Öğrenci nesnesi oluşturucu
    public Student(String name) {
        super(name);
    }

    // Öğrencinin sepetini döndürür
    public LessonCart<Course> getCart() {
        return cart;
    }

    // Öğrenci panelini açar
    @Override
    public void showMenu() {
        new StudentPanel(this).setVisible(true);
    }
}