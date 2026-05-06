import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class ViewExpenses extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewExpenses() {
        setTitle("View Expenses");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color bg = new Color(18, 22, 28);
        Color card = new Color(40, 45, 60);

        JPanel root = new JPanel();
        root.setBackground(bg);
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));

        // ===== HEADER =====
        JLabel title = new JLabel("View Expenses");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 25, 5, 0));

        JLabel subtitle = new JLabel("Manage and edit your records");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setBorder(BorderFactory.createEmptyBorder(0, 25, 15, 0));

        root.add(title);
        root.add(subtitle);

        // ===== CARD =====
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(card);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // TABLE
        String[] columns = {"ID", "Title", "Amount", "Category", "Date"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        // ===== TABLE STYLING =====
        table.setBackground(new Color(30, 35, 45));
        table.setForeground(Color.WHITE);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setGridColor(new Color(60, 60, 60));

        table.setSelectionBackground(new Color(70, 120, 200));
        table.setSelectionForeground(Color.WHITE);

        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(50, 55, 70));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        cardPanel.add(scrollPane, BorderLayout.CENTER);

        root.add(cardPanel);

        // ===== BUTTONS =====
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(bg);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JButton editBtn = createButton("Edit Selected");
        JButton deleteBtn = createButton("Delete Selected");

        editBtn.addActionListener(e -> editExpense());
        deleteBtn.addActionListener(e -> deleteExpense());

        btnPanel.add(editBtn);
        btnPanel.add(Box.createHorizontalStrut(10));
        btnPanel.add(deleteBtn);

        root.add(btnPanel);

        add(root);

        loadData();
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(60, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadData() {
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

            String sql = "SELECT * FROM expenses";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getString("date")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteExpense() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first!");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);

        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

            String sql = "DELETE FROM expenses WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            pst.executeUpdate();
            con.close();

            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(this, "Deleted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void editExpense() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first!");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);

        JTextField titleField = new JTextField(model.getValueAt(selectedRow, 1).toString());
        JTextField amountField = new JTextField(model.getValueAt(selectedRow, 2).toString());
        JTextField categoryField = new JTextField(model.getValueAt(selectedRow, 3).toString());
        JTextField dateField = new JTextField(model.getValueAt(selectedRow, 4).toString());

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(new JLabel("Title"));
        panel.add(titleField);
        panel.add(new JLabel("Amount"));
        panel.add(amountField);
        panel.add(new JLabel("Category"));
        panel.add(categoryField);
        panel.add(new JLabel("Date"));
        panel.add(dateField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Edit Expense", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

                String sql = "UPDATE expenses SET title=?, amount=?, category=?, date=? WHERE id=?";
                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, titleField.getText());
                pst.setDouble(2, Double.parseDouble(amountField.getText()));
                pst.setString(3, categoryField.getText());
                pst.setString(4, dateField.getText());
                pst.setInt(5, id);

                pst.executeUpdate();
                con.close();

                model.setValueAt(titleField.getText(), selectedRow, 1);
                model.setValueAt(Double.parseDouble(amountField.getText()), selectedRow, 2);
                model.setValueAt(categoryField.getText(), selectedRow, 3);
                model.setValueAt(dateField.getText(), selectedRow, 4);

                JOptionPane.showMessageDialog(this, "Updated successfully!");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}