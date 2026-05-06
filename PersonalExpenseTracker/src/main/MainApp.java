import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class MainApp {
    public static void main(String[] args) {
    try {
        Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");
        Statement st = con.createStatement();

        // expenses table
        st.execute("CREATE TABLE IF NOT EXISTS expenses (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, " +
                "amount REAL, " +
                "category TEXT, " +
                "date TEXT)");

        // users table
        st.execute("CREATE TABLE IF NOT EXISTS users (" +
                "username TEXT, " +
                "password TEXT)");

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    if (DatabaseHelper.userExists()) {
        new LoginPage().setVisible(true);
    } else {
        new SignupPage().setVisible(true);
    }
    }
}