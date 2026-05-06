import java.sql.*;

public class DatabaseHelper {

    public static void insertExpense(String title, double amount, String category, String date) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

            String sql = "INSERT INTO expenses(title, amount, category, date) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, title);
            pst.setDouble(2, amount);
            pst.setString(3, category);
            pst.setString(4, date);

            pst.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static double getTotalExpenses() {
    double total = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT SUM(amount) FROM expenses";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            total = rs.getDouble(1);
        }

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return total;
    }
    
    public static int getTransactionCount() {
    int count = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT COUNT(*) FROM expenses";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            count = rs.getInt(1);
        }

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return count;
    }
    
    public static double getThisMonthExpenses() {
    double total = 0;

    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT SUM(amount) FROM expenses " +
                     "WHERE strftime('%m', date) = strftime('%m', 'now') " +
                     "AND strftime('%Y', date) = strftime('%Y', 'now')";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            total = rs.getDouble(1);
        }

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }

    return total;
    }
    
    public static void clearThisMonthData() {
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "DELETE FROM expenses " +
                     "WHERE strftime('%m', date) = strftime('%m', 'now') " +
                     "AND strftime('%Y', date) = strftime('%Y', 'now')";

        PreparedStatement pst = con.prepareStatement(sql);
        pst.executeUpdate();

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
    public static boolean userExists() {
    boolean exists = false;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT COUNT(*) FROM users";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next() && rs.getInt(1) > 0) {
            exists = true;
        }

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return exists;
    }
    
    public static void insertUser(String username, String password) {
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "INSERT INTO users(username, password) VALUES (?, ?)";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, username);
        pst.setString(2, password);

        pst.executeUpdate();
        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
    public static boolean validateUser(String username, String password) {
    boolean valid = false;

    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, username);
        pst.setString(2, password);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            valid = true;
        }

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }

    return valid;
    }
    
    public static double getFilteredSum(String column, String value) {
    double total = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT SUM(amount) FROM expenses WHERE " + column + "=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, value);

        ResultSet rs = pst.executeQuery();
        if (rs.next()) total = rs.getDouble(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return total;
    }
    
    public static void deleteByFilter(String column, String value) {
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "DELETE FROM expenses WHERE " + column + "=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, value);

        pst.executeUpdate();
        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
    public static double getAverage() {
    double val = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        ResultSet rs = con.createStatement().executeQuery("SELECT AVG(amount) FROM expenses");

        if (rs.next()) val = rs.getDouble(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return val;
    }
    
    public static double getMax() {
    double val = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        ResultSet rs = con.createStatement().executeQuery("SELECT MAX(amount) FROM expenses");

        if (rs.next()) val = rs.getDouble(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return val;
    }
    
    public static double getMin() {
    double val = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        ResultSet rs = con.createStatement().executeQuery("SELECT MIN(amount) FROM expenses");

        if (rs.next()) val = rs.getDouble(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return val;
    }
    
    public static double getFilteredAvg(String column, String value) {
    double val = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT AVG(amount) FROM expenses WHERE " + column + "=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, value);

        ResultSet rs = pst.executeQuery();
        if (rs.next()) val = rs.getDouble(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return val;
    }
    
    public static double getFilteredMax(String column, String value) {
    double val = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT MAX(amount) FROM expenses WHERE " + column + "=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, value);

        ResultSet rs = pst.executeQuery();
        if (rs.next()) val = rs.getDouble(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return val;
    }
    
    public static double getFilteredMin(String column, String value) {
    double val = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT MIN(amount) FROM expenses WHERE " + column + "=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, value);

        ResultSet rs = pst.executeQuery();
        if (rs.next()) val = rs.getDouble(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return val;
    }
    
    public static int getFilteredCount(String column, String value) {
    int count = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

        String sql = "SELECT COUNT(*) FROM expenses WHERE " + column + "=?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, value);

        ResultSet rs = pst.executeQuery();
        if (rs.next()) count = rs.getInt(1);

        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return count;
    }
}