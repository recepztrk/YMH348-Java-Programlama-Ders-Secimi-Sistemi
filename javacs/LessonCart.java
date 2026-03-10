package javacs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Öğrencinin sepetini temsil eden generic sınıf
public class LessonCart<T extends Course> {
    private List<T> courses = new ArrayList<>();
    private int totalCredits = 0;
    private boolean saved = false;

    // Sepete ders ekler
    public void addCourse(T course) {
        if(saved) {
            throw new IllegalStateException("Sepet zaten kaydedildi");
        }
        if(course == null || !course.isOpen()) {
            throw new IllegalArgumentException("Geçersiz veya kapalı ders");
        }
        if(courses.contains(course)) {
            throw new IllegalArgumentException("Ders zaten sepette");
        }
        if(totalCredits + course.getCredit() > 30) {
            throw new IllegalArgumentException("Kredi limiti aşıldı");
        }
        courses.add(course);
        totalCredits += course.getCredit();
    }

    // Sepetten ders çıkarır
    public void removeCourse(T course) {
        if(saved) {
            throw new IllegalStateException("Sepet zaten kaydedildi");
        }
        if(!courses.remove(course)) {
            throw new IllegalArgumentException("Ders sepette yok");
        }
        totalCredits -= course.getCredit();
    }

    // Sepetteki dersleri döndürür (değiştirilemez liste)
    public List<T> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    // Toplam kredi bilgisini döndürür
    public int getTotalCredits() {
        return totalCredits;
    }

    // Sepeti kaydeder (artık değiştirilemez)
    public void save() {
        saved = true;
    }

    // Sepetin kaydedilip kaydedilmediğini döndürür
    public boolean isSaved() {
        return saved;
    }
}