package javacs;

public class Course {
    private String code;
    private String name;
    private int credit;
    private boolean open;

    // Ders nesnesi oluşturucu
    public Course(String code, String name, int credit, boolean open) {
        this.code = code;
        this.name = name;
        this.credit = credit;
        this.open = open;
    }

    // Ders kodunu döndürür
    public String getCode() {
        return code;
    }

    // Ders adını döndürür
    public String getName() {
        return name;
    }

    // Dersin kredi bilgisini döndürür
    public int getCredit() {
        return credit;
    }

    // Dersin açık olup olmadığını döndürür
    public boolean isOpen() {
        return open;
    }

    // Dersin açık/kapalı durumunu ayarlar
    public void setOpen(boolean open) {
        this.open = open;
    }

    // JList ve diğer yerlerde dersin nasıl görüneceğini belirler
    @Override
    public String toString() {
        return code + " - " + name + " (" + credit + " kr)" + (open ? "" : " [Kapalı]");
    }
}