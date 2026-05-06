import javax.swing.*;
import java.awt.*;

public class SignupPage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public SignupPage() {
        setTitle("Signup");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Color bg = new Color(18, 22, 28);
        Color card = new Color(40, 45, 60);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(bg);

        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(card);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        cardPanel.setPreferredSize(new Dimension(280, 260));

        JLabel title = new JLabel("Create Account");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Sign up to get started");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = createField("Username");
        passwordField = createPasswordField("Password");

        JButton signupBtn = new JButton("Signup");
        signupBtn.setBackground(new Color(60, 120, 255));
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setFocusPainted(false);
        signupBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        signupBtn.addActionListener(e -> signup());

        JLabel loginLink = new JLabel("Already have an account? Login");
        loginLink.setForeground(new Color(120, 170, 255));
        loginLink.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loginLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginLink.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginLink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                new LoginPage().setVisible(true);
                dispose();
            }
        });

        cardPanel.add(title);
        cardPanel.add(Box.createVerticalStrut(5));
        cardPanel.add(subtitle);
        cardPanel.add(Box.createVerticalStrut(15));

        cardPanel.add(usernameField);
        cardPanel.add(Box.createVerticalStrut(10));
        cardPanel.add(passwordField);
        cardPanel.add(Box.createVerticalStrut(15));

        cardPanel.add(signupBtn);
        cardPanel.add(Box.createVerticalStrut(10));
        cardPanel.add(loginLink);

        root.add(cardPanel);
        add(root);
    }

    private JTextField createField(String placeholder) {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setBackground(new Color(30, 35, 45));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);

        field.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 100, 180)),
                placeholder,
                0, 0,
                new Font("Segoe UI", Font.PLAIN, 12),
                new Color(180, 200, 255)
        ));

        return field;
    }

    private JPasswordField createPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setBackground(new Color(30, 35, 45));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);

        field.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 100, 180)),
                placeholder,
                0, 0,
                new Font("Segoe UI", Font.PLAIN, 12),
                new Color(180, 200, 255)
        ));

        return field;
    }

    private void signup() {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());

        DatabaseHelper.insertUser(user, pass);

        JOptionPane.showMessageDialog(this, "User created!");

        new LoginPage().setVisible(true);
        dispose();
    }
}