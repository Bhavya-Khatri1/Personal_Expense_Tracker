import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private JLabel totalLabel, monthLabel, countLabel;

    public Dashboard() {
        setTitle("Expense Tracker");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Color bgColor = new Color(18, 22, 28);
        Color sidebarColor = new Color(28, 32, 42);
        Color cardColor = new Color(40, 45, 60);

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel();
        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel appTitle = new JLabel("Expense Tracker");
        appTitle.setForeground(Color.WHITE);
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        appTitle.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 10));

        JLabel subtitle = new JLabel("Manage your money");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 10));

        sidebar.add(appTitle);
        sidebar.add(subtitle);

        JButton dashBtn = createSidebarButton("Dashboard");
        dashBtn.setEnabled(false); // active feel

        JButton addBtn = createSidebarButton("Add Expense");
        JButton viewBtn = createSidebarButton("View Expenses");
        JButton advBtn = createSidebarButton("Advanced");
        JButton clearBtn = createSidebarButton("Clear This Month");

        addBtn.addActionListener(e -> new AddExpense().setVisible(true));
        viewBtn.addActionListener(e -> new ViewExpenses().setVisible(true));
        advBtn.addActionListener(e -> new AdvancedOperations().setVisible(true));

        clearBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete ALL expenses for this month?",
                    "Confirm", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                DatabaseHelper.clearThisMonthData();
                JOptionPane.showMessageDialog(this, "This month's data cleared!");
                refreshStats();
            }
        });

        sidebar.add(dashBtn);
        sidebar.add(addBtn);
        sidebar.add(viewBtn);
        sidebar.add(advBtn);
        sidebar.add(clearBtn);

        sidebar.add(Box.createVerticalGlue());

        JButton refreshBtn = createSidebarButton("Refresh");
        refreshBtn.addActionListener(e -> refreshStats());
        sidebar.add(refreshBtn);

        add(sidebar, BorderLayout.WEST);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(bgColor);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        JLabel title = new JLabel("Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        JLabel subtitle2 = new JLabel("Track your spending at a glance");
        subtitle2.setForeground(Color.GRAY);
        subtitle2.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(bgColor);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(subtitle2);

        header.add(titlePanel, BorderLayout.WEST);
        mainPanel.add(header);

        // ===== STATS =====
        JPanel statsWrapper = new JPanel();
        statsWrapper.setLayout(new BorderLayout());
        statsWrapper.setBackground(bgColor);
        statsWrapper.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        JLabel statsLabel = new JLabel("Statistics");
        statsLabel.setForeground(Color.WHITE);
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        statsWrapper.add(statsLabel, BorderLayout.NORTH);

        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        cardsPanel.setBackground(bgColor);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        totalLabel = new JLabel();
        monthLabel = new JLabel();
        countLabel = new JLabel();

        cardsPanel.add(createCard("Total Spent", totalLabel, "All time expenses"));
        cardsPanel.add(createCard("This Month", monthLabel, "Current month usage"));
        cardsPanel.add(createCard("Transactions", countLabel, "Total records"));

        statsWrapper.add(cardsPanel, BorderLayout.CENTER);
        mainPanel.add(statsWrapper);

        // ===== ACTIONS =====
        JPanel actionWrapper = new JPanel(new BorderLayout());
        actionWrapper.setBackground(bgColor);
        actionWrapper.setBorder(BorderFactory.createEmptyBorder(10, 25, 20, 25));

        JLabel actionsLabel = new JLabel("Quick Actions");
        actionsLabel.setForeground(Color.WHITE);
        actionsLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        actionWrapper.add(actionsLabel, BorderLayout.NORTH);

        JPanel actionPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        actionPanel.setBackground(bgColor);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        actionPanel.add(createActionButton("Add Expense", "Record a new expense", () -> new AddExpense().setVisible(true)));
        actionPanel.add(createActionButton("View Expenses", "See all entries", () -> new ViewExpenses().setVisible(true)));
        actionPanel.add(createActionButton("Advanced", "Analytics & filters", () -> new AdvancedOperations().setVisible(true)));
        actionPanel.add(createActionButton("Clear Month", "Delete this month's data", () -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete ALL expenses for this month?",
                    "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                DatabaseHelper.clearThisMonthData();
                refreshStats();
            }
        }));

        actionWrapper.add(actionPanel, BorderLayout.CENTER);
        mainPanel.add(actionWrapper);

        add(mainPanel, BorderLayout.CENTER);

        refreshStats();
    }

    private void refreshStats() {
        totalLabel.setText("₹ " + DatabaseHelper.getTotalExpenses());
        monthLabel.setText("₹ " + DatabaseHelper.getThisMonthExpenses());
        countLabel.setText(String.valueOf(DatabaseHelper.getTransactionCount()));
    }

    private JPanel createCard(String title, JLabel value, String desc) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(40, 45, 60));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel t = new JLabel(title);
        t.setForeground(Color.GRAY);

        value.setForeground(Color.WHITE);
        value.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JLabel d = new JLabel(desc);
        d.setForeground(Color.GRAY);
        d.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        panel.add(t);
        panel.add(Box.createVerticalStrut(8));
        panel.add(value);
        panel.add(Box.createVerticalStrut(5));
        panel.add(d);

        return panel;
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setBackground(new Color(45, 50, 65));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JPanel createActionButton(String title, String desc, Runnable action) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(60, 120, 255));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel t = new JLabel(title);
        t.setForeground(Color.WHITE);
        t.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel d = new JLabel(desc);
        d.setForeground(new Color(220, 220, 220));
        d.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        panel.add(t);
        panel.add(Box.createVerticalStrut(5));
        panel.add(d);

        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                action.run();
            }
        });

        return panel;
    }

    public static void main(String[] args) {
        new Dashboard().setVisible(true);
    }
}