import javax.swing.*;
import java.awt.*;

public class AddExpense extends JFrame {

    JTextField titleField, amountField, categoryField, dateField;

    public AddExpense() {
        setTitle("Add Expense");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color bg = new Color(18, 22, 28);
        Color card = new Color(40, 45, 60);

        JPanel root = new JPanel();
        root.setBackground(bg);
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));

        // ===== HEADER =====
        JLabel title = new JLabel("Add Expense");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 25, 5, 0));

        JLabel subtitle = new JLabel("Record your spending");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setBorder(BorderFactory.createEmptyBorder(0, 25, 15, 0));

        root.add(title);
        root.add(subtitle);

        // ===== CARD =====
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(card);
        cardPanel.setLayout(new GridLayout(4, 2, 15, 15));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        titleField = createField();
        amountField = createField();
        categoryField = createField();
        dateField = createField();

        cardPanel.add(createLabel("Title"));
        cardPanel.add(titleField);

        cardPanel.add(createLabel("Amount"));
        cardPanel.add(amountField);

        cardPanel.add(createLabel("Category"));
        cardPanel.add(categoryField);

        cardPanel.add(createLabel("Date (YYYY-MM-DD)"));
        cardPanel.add(dateField);

        root.add(cardPanel);

        // ===== BUTTON =====
        JButton addBtn = new JButton("Add Expense");
        addBtn.setBackground(new Color(60, 120, 255));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        addBtn.addActionListener(e -> addExpense());

        JPanel btnWrapper = new JPanel();
        btnWrapper.setBackground(bg);
        btnWrapper.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        btnWrapper.add(addBtn);

        root.add(btnWrapper);

        add(root);
    }

    // ===== HELPERS =====

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(30, 35, 45));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return field;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return label;
    }

    private void addExpense() {

        String date = dateField.getText();

        // validate date format
        if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this, "Enter date as YYYY-MM-DD");
            return;
        }

        try {
            DatabaseHelper.insertExpense(
                    titleField.getText(),
                    Double.parseDouble(amountField.getText()),
                    categoryField.getText(),
                    date
            );

            JOptionPane.showMessageDialog(this, "Expense Added!");

            // clear fields after adding
            titleField.setText("");
            amountField.setText("");
            categoryField.setText("");
            dateField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }
}