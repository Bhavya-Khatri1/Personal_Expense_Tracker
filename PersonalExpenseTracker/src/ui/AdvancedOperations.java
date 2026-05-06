import javax.swing.*;
import java.awt.*;

public class AdvancedOperations extends JFrame {

    JComboBox<String> columnBox;
    JTextField valueField;
    JLabel resultLabel;

    public AdvancedOperations() {
        setTitle("Advanced Operations");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color bg = new Color(18, 22, 28);
        Color card = new Color(40, 45, 60);

        JPanel root = new JPanel();
        root.setBackground(bg);
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));

        // ===== HEADER =====
        JLabel title = new JLabel("Advanced Operations");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 25, 5, 0));

        JLabel subtitle = new JLabel("Analytics, filters and bulk actions");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setBorder(BorderFactory.createEmptyBorder(0, 25, 15, 0));

        root.add(title);
        root.add(subtitle);

        // ===== GLOBAL =====
        JPanel globalPanel = createCard("Global Aggregates");

        JButton totalBtn = createBtn("Total");
        JButton avgBtn = createBtn("Average");
        JButton maxBtn = createBtn("Max");
        JButton minBtn = createBtn("Min");
        JButton countBtn = createBtn("Count");

        totalBtn.addActionListener(e -> show("Total: ₹ " + DatabaseHelper.getTotalExpenses()));
        avgBtn.addActionListener(e -> show("Average: ₹ " + DatabaseHelper.getAverage()));
        maxBtn.addActionListener(e -> show("Max: ₹ " + DatabaseHelper.getMax()));
        minBtn.addActionListener(e -> show("Min: ₹ " + DatabaseHelper.getMin()));
        countBtn.addActionListener(e -> show("Count: " + DatabaseHelper.getTransactionCount()));

        globalPanel.add(totalBtn);
        globalPanel.add(avgBtn);
        globalPanel.add(maxBtn);
        globalPanel.add(minBtn);
        globalPanel.add(countBtn);

        root.add(globalPanel);

        // ===== FILTER INPUT =====
        JPanel filterPanel = createCard("Filter");

        columnBox = new JComboBox<>(new String[]{"category", "date", "amount", "title"});
        valueField = createField();

        filterPanel.add(createLabel("Column"));
        filterPanel.add(columnBox);
        filterPanel.add(createLabel("Value"));
        filterPanel.add(valueField);

        root.add(filterPanel);

        // ===== FILTERED =====
        JPanel filteredPanel = createCard("Filtered Aggregates");

        JButton fTotal = createBtn("Total");
        JButton fAvg = createBtn("Average");
        JButton fMax = createBtn("Max");
        JButton fMin = createBtn("Min");
        JButton fCount = createBtn("Count");

        fTotal.addActionListener(e -> runFilter("sum"));
        fAvg.addActionListener(e -> runFilter("avg"));
        fMax.addActionListener(e -> runFilter("max"));
        fMin.addActionListener(e -> runFilter("min"));
        fCount.addActionListener(e -> runFilter("count"));

        filteredPanel.add(fTotal);
        filteredPanel.add(fAvg);
        filteredPanel.add(fMax);
        filteredPanel.add(fMin);
        filteredPanel.add(fCount);

        root.add(filteredPanel);

        // ===== DELETE =====
        JPanel deletePanel = createCard("Danger Zone");

        JButton deleteBtn = new JButton("Delete by Filter");
        deleteBtn.setBackground(new Color(200, 80, 80));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);

        deleteBtn.addActionListener(e -> {
            String col = columnBox.getSelectedItem().toString();
            String val = valueField.getText();

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete matching records?", "Confirm", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                DatabaseHelper.deleteByFilter(col, val);
                show("Deleted successfully");
            }
        });

        deletePanel.add(deleteBtn);
        root.add(deletePanel);

        // ===== RESULT =====
        resultLabel = new JLabel("Result: ");
        resultLabel.setForeground(Color.WHITE);
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        resultLabel.setBorder(BorderFactory.createEmptyBorder(15, 25, 20, 0));

        root.add(resultLabel);

        add(root);
    }

    // ===== FILTER LOGIC =====
    private void runFilter(String type) {
        String col = columnBox.getSelectedItem().toString();
        String val = valueField.getText();

        switch (type) {
            case "sum":
                show("Filtered Total: ₹ " + DatabaseHelper.getFilteredSum(col, val));
                break;
            case "avg":
                show("Filtered Avg: ₹ " + DatabaseHelper.getFilteredAvg(col, val));
                break;
            case "max":
                show("Filtered Max: ₹ " + DatabaseHelper.getFilteredMax(col, val));
                break;
            case "min":
                show("Filtered Min: ₹ " + DatabaseHelper.getFilteredMin(col, val));
                break;
            case "count":
                show("Filtered Count: " + DatabaseHelper.getFilteredCount(col, val));
                break;
        }
    }

    // ===== UI HELPERS =====

    private JPanel createCard(String title) {
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBackground(new Color(40, 45, 60));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel t = new JLabel(title);
        t.setForeground(Color.WHITE);
        t.setFont(new Font("Segoe UI", Font.BOLD, 14));

        wrapper.add(t, BorderLayout.NORTH);
        wrapper.add(panel, BorderLayout.CENTER);

        return panel;
    }

    private JButton createBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(60, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return btn;
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(30, 35, 45));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
        return field;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.LIGHT_GRAY);
        return label;
    }

    private void show(String text) {
        resultLabel.setText(text);
    }
}