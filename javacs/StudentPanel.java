package javacs;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class StudentPanel extends JFrame {
    private Student student;
    private JList<Course> listCourses;
    private DefaultListModel<Course> listModel;
    private JList<Course> cartList;
    private DefaultListModel<Course> cartModel;
    private JButton addBtn, removeBtn, saveBtn, exitBtn, viewCartBtn;
    private JTextField searchField;

    public StudentPanel(Student student) {
        this.student = student;
        setTitle("Öğrenci Paneli - " + student.getName());
        setSize(750, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        listModel = new DefaultListModel<>();
        for(Course c : CourseRepository.getCourses()) {
            listModel.addElement(c);
        }
        listCourses = new JList<>(listModel);
        listCourses.setFont(new Font("Arial", Font.PLAIN, 15));
        listCourses.setCellRenderer(new CourseCellRenderer());
        listCourses.setBorder(BorderFactory.createTitledBorder("Açık Dersler"));

        cartModel = new DefaultListModel<>();
        for(Course c : student.getCart().getCourses()) {
            cartModel.addElement(c);
        }
        cartList = new JList<>(cartModel);
        cartList.setFont(new Font("Arial", Font.PLAIN, 15));
        cartList.setBorder(BorderFactory.createTitledBorder("Sepetiniz"));

        searchField = new JTextField(20);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setToolTipText("Ders ara...");
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filterCourses(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filterCourses(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filterCourses(); }
        });

        addBtn = new JButton("Ekle");
        removeBtn = new JButton("Sil");
        saveBtn = new JButton("Sepeti Kaydet");
        exitBtn = new JButton("Çıkış");
        viewCartBtn = new JButton("Sepeti Detaylı Gör");

        Color ekleRenk = new Color(76, 175, 80);
        Color silRenk = new Color(244, 67, 54);
        Color kaydetRenk = new Color(33, 150, 243);
        Color cikisRenk = new Color(158, 158, 158);
        Color detayRenk = new Color(255, 193, 7);
        addBtn.setBackground(ekleRenk);
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        removeBtn.setBackground(silRenk);
        removeBtn.setForeground(Color.WHITE);
        removeBtn.setFocusPainted(false);
        saveBtn.setBackground(kaydetRenk);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        exitBtn.setBackground(cikisRenk);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        viewCartBtn.setBackground(detayRenk);
        viewCartBtn.setForeground(Color.BLACK);
        viewCartBtn.setFocusPainted(false);
        Font btnFont = new Font("Arial", Font.BOLD, 14);
        addBtn.setFont(btnFont);
        removeBtn.setFont(btnFont);
        saveBtn.setFont(btnFont);
        exitBtn.setFont(btnFont);
        viewCartBtn.setFont(btnFont);
        addBtn.setPreferredSize(new Dimension(130, 35));
        removeBtn.setPreferredSize(new Dimension(130, 35));
        saveBtn.setPreferredSize(new Dimension(130, 35));
        exitBtn.setPreferredSize(new Dimension(130, 35));
        viewCartBtn.setPreferredSize(new Dimension(170, 35));

        addBtn.addActionListener(e -> onAdd());
        removeBtn.addActionListener(e -> onRemove());
        saveBtn.addActionListener(e -> onSave());
        exitBtn.addActionListener(e -> dispose());
        viewCartBtn.addActionListener(e -> showCartDialog());

        JPanel panel = new JPanel(new BorderLayout());
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        btnPanel.setBackground(new Color(245, 245, 245));
        btnPanel.add(addBtn);
        btnPanel.add(removeBtn);
        btnPanel.add(saveBtn);
        btnPanel.add(viewCartBtn);
        btnPanel.add(exitBtn);

        JPanel listsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        listsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        listsPanel.add(new JScrollPane(listCourses));
        listsPanel.add(new JScrollPane(cartList));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Ders Ara: "));
        searchPanel.add(searchField);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(listsPanel, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
        updateButtonStates();
    }

    private static class CourseCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Course) {
                Course course = (Course) value;
                if (!course.isOpen()) {
                    c.setForeground(Color.GRAY);
                } else {
                    c.setForeground(isSelected ? Color.WHITE : Color.BLACK);
                }
            }
            return c;
        }
    }

    private void filterCourses() {
        String query = searchField.getText().toLowerCase();
        listModel.clear();
        List<Course> filtered = CourseRepository.getCourses().stream()
                .filter(c -> c.getName().toLowerCase().contains(query) || c.getCode().toLowerCase().contains(query))
                .collect(Collectors.toList());
        for (Course c : filtered) {
            listModel.addElement(c);
        }
    }

    private void onAdd() {
        Course selected = listCourses.getSelectedValue();
        try {
            student.getCart().addCourse(selected);
            cartModel.addElement(selected);
            JOptionPane.showMessageDialog(this, "Ders sepete eklendi");
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
        updateButtonStates();
    }

    private void onRemove() {
        Course selected = cartList.getSelectedValue();
        try {
            student.getCart().removeCourse(selected);
            cartModel.removeElement(selected);
            JOptionPane.showMessageDialog(this, "Ders sepetten çıkarıldı");
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
        updateButtonStates();
    }

    private void onSave() {
        try {
            student.getCart().save();
            JOptionPane.showMessageDialog(this, "Sepet kaydedildi");
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
        updateButtonStates();
    }

    private void showCartDialog() {
        JDialog dialog = new JDialog(this, "Sepet Detayı", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 15));
        StringBuilder sb = new StringBuilder();
        sb.append("Ders Kodu | Ders Adı | Kredi\n");
        sb.append("-------------------------------\n");
        for (Course c : student.getCart().getCourses()) {
            sb.append(String.format("%s | %s | %d\n", c.getCode(), c.getName(), c.getCredit()));
        }
        sb.append("\nToplam Kredi: " + student.getCart().getTotalCredits());
        area.setText(sb.toString());
        dialog.add(new JScrollPane(area));
        dialog.setVisible(true);
    }

    private void updateButtonStates() {
        boolean enabled = !student.getCart().isSaved();
        addBtn.setEnabled(enabled);
        removeBtn.setEnabled(enabled);
        saveBtn.setEnabled(enabled);
    }
}