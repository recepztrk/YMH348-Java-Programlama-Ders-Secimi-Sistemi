package javacs;

import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    // Tüm derslerin tutulduğu liste (statik)
    private static List<Course> courses = new ArrayList<>();

    // Başlangıçta örnek dersler ekleniyor
    static {
        courses.add(new Course("YMH352", "Formal Dil ve Otomata Kuramı", 6, true));
        courses.add(new Course("YMH340", "Veri Madenciliği", 4, true));
        courses.add(new Course("YMH348", "Java Programlama", 4, true));
        courses.add(new Course("YMH218", "Veri Yapıları", 4, false));
        courses.add(new Course("YMH339", "Veri Tabanı Yönetim Sistemleri", 3, true));
        courses.add(new Course("YMH345", "Bilgisayar Ağları", 4, false));
        courses.add(new Course("YMH334", "Fonksiyon Temelli Programlama", 4, true));
        courses.add(new Course("YMH354", "Web Tasarımı ve Programlama", 5, true));
        courses.add(new Course("YMH224", "İleri Düzey Programlama Teknikleri", 4, false));
    }

    // Tüm dersleri döndürür
    public static List<Course> getCourses() {
        return courses;
    }

    // Koduna göre dersi bulur
    public static Course findCourse(String code) {
        for(Course c : courses) {
            if(c.getCode().equalsIgnoreCase(code)) return c;
        }
        return null;
    }

    // Yeni ders ekler
    public static void addCourse(Course course) {
        if(findCourse(course.getCode()) != null) {
            throw new IllegalArgumentException("Bu kodda bir ders zaten var");
        }
        courses.add(course);
    }

    // Dersi siler
    public static void removeCourse(String code) {
        Course c = findCourse(code);
        if(c == null) {
            throw new IllegalArgumentException("Ders bulunamadı");
        }
        courses.remove(c);
    }
}