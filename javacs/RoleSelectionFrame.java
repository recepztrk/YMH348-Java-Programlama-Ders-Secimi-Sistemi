package javacs;

import javax.swing.*;
import java.awt.*;

public class RoleSelectionFrame extends JFrame {
    public RoleSelectionFrame() {
        setTitle("JAVACS Rol Seçimi");
        setSize(350, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Başlık etiketi
        JLabel titleLabel = new JLabel("Lütfen rolünüzü seçin", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Buton paneli
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));

        JButton studentBtn = new JButton("Öğrenci");
        JButton adminBtn = new JButton("Yönetici");

        // Butonları güzelleştir
        Color ogrenciRenk = new Color(33, 150, 243);
        Color adminRenk = new Color(76, 175, 80);
        studentBtn.setBackground(ogrenciRenk);
        studentBtn.setForeground(Color.WHITE);
        studentBtn.setFocusPainted(false);
        adminBtn.setBackground(adminRenk);
        adminBtn.setForeground(Color.WHITE);
        adminBtn.setFocusPainted(false);
        Font btnFont = new Font("Arial", Font.BOLD, 15);
        studentBtn.setFont(btnFont);
        adminBtn.setFont(btnFont);
        studentBtn.setPreferredSize(new Dimension(120, 40));
        adminBtn.setPreferredSize(new Dimension(120, 40));

        // Butonlara tıklanınca ilgili paneli açar
        studentBtn.addActionListener(e -> {
            String name = null;
            while (name == null || name.trim().isEmpty()) {
                name = JOptionPane.showInputDialog(this, "Lütfen adınızı giriniz:", "Öğrenci Girişi", JOptionPane.QUESTION_MESSAGE);
                if (name == null) return; // İptal edildi
                if (name.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "İsim boş bırakılamaz!", "Uyarı", JOptionPane.WARNING_MESSAGE);
                }
            }
            new Student(name.trim()).showMenu();
        });
        adminBtn.addActionListener(e -> {
            String name = null;
            while (name == null || name.trim().isEmpty()) {
                name = JOptionPane.showInputDialog(this, "Lütfen adınızı giriniz:", "Yönetici Girişi", JOptionPane.QUESTION_MESSAGE);
                if (name == null) return; // İptal edildi
                if (name.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "İsim boş bırakılamaz!", "Uyarı", JOptionPane.WARNING_MESSAGE);
                }
            }
            new Admin(name.trim()).showMenu();
        });

        buttonPanel.add(studentBtn);
        buttonPanel.add(adminBtn);
        add(buttonPanel, BorderLayout.CENTER);
    }

    // Programın başlangıç noktası
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RoleSelectionFrame().setVisible(true));
    }
}