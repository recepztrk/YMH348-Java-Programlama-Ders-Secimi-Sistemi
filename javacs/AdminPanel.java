package javacs;

import javax.swing.*;
import java.awt.*;

// Yönetici (Admin) için ders ekleme ve silme işlemlerinin yapıldığı arayüz paneli
public class AdminPanel extends JFrame {
    private Admin admin;
    private DefaultListModel<Course> listModel;
    private JList<Course> listCourses;

    // AdminPanel arayüzünü başlatır
    public AdminPanel(Admin admin) {
        this.admin = admin;
        setTitle("Admin Paneli - " + admin.getName());
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
    }

    // Arayüz bileşenlerini oluşturur ve düzenler
    private void initComponents() {
        listModel = new DefaultListModel<>();
        // Mevcut dersleri listeye ekle
        for(Course c : CourseRepository.getCourses()) {
            listModel.addElement(c);
        }
        listCourses = new JList<>(listModel);
        listCourses.setFont(new Font("Arial", Font.PLAIN, 15));
        listCourses.setBorder(BorderFactory.createTitledBorder("Dersler"));

        // Butonları oluştur ve stillendir
        JButton addBtn = new JButton("Ders Ekle");
        JButton removeBtn = new JButton("Ders Sil");
        JButton exitBtn = new JButton("Çıkış");

        Color anaRenk = new Color(33, 150, 243);
        Color silRenk = new Color(244, 67, 54);
        Color cikisRenk = new Color(158, 158, 158);
        addBtn.setBackground(anaRenk);
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        removeBtn.setBackground(silRenk);
        removeBtn.setForeground(Color.WHITE);
        removeBtn.setFocusPainted(false);
        exitBtn.setBackground(cikisRenk);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        Font btnFont = new Font("Arial", Font.BOLD, 14);
        addBtn.setFont(btnFont);
        removeBtn.setFont(btnFont);
        exitBtn.setFont(btnFont);

        addBtn.setPreferredSize(new Dimension(130, 35));
        removeBtn.setPreferredSize(new Dimension(130, 35));
        exitBtn.setPreferredSize(new Dimension(130, 35));

        // Butonlara tıklanınca ilgili işlemleri çağır
        addBtn.addActionListener(e -> onAdd());
        removeBtn.addActionListener(e -> onRemove());
        exitBtn.addActionListener(e -> dispose());

        // Butonları bir panele ekle
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        btnPanel.add(addBtn);
        btnPanel.add(removeBtn);
        btnPanel.add(exitBtn);
        btnPanel.setBackground(new Color(245, 245, 245));

        // Ders listesini kaydırılabilir panele ekle
        JScrollPane scrollPane = new JScrollPane(listCourses);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    // Yeni ders ekleme işlemini gerçekleştirir
    private void onAdd() {
        JTextField codeField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField creditField = new JTextField();
        JCheckBox openBox = new JCheckBox("Açık", true);
        JPanel panel = new JPanel(new GridLayout(0,1, 0, 5));
        panel.add(new JLabel("Kod:"));
        panel.add(codeField);
        panel.add(new JLabel("Ad:"));
        panel.add(nameField);
        panel.add(new JLabel("Kredi:"));
        panel.add(creditField);
        panel.add(openBox);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        int result = JOptionPane.showConfirmDialog(this, panel, "Ders Ekle", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                String code = codeField.getText().trim();
                String name = nameField.getText().trim();
                int credit = Integer.parseInt(creditField.getText().trim());
                boolean open = openBox.isSelected();
                // Yeni dersi repository'ye ekle ve listeyi güncelle
                CourseRepository.addCourse(new Course(code, name, credit, open));
                listModel.addElement(CourseRepository.findCourse(code));
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    // Seçili dersi silme işlemini gerçekleştirir
    private void onRemove() {
        Course selected = listCourses.getSelectedValue();
        if(selected == null) return;
        try {
            // Dersi repository'den sil ve listeyi güncelle
            CourseRepository.removeCourse(selected.getCode());
            listModel.removeElement(selected);
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
