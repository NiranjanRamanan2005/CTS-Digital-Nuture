import java.sql.*;
public class  {
    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "root123";
    public static void transfer(int fromAcc, int toAcc, double amount) {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            con.setAutoCommit(false);
            PreparedStatement debit = con.prepareStatement(
                "UPDATE accounts SET balance = balance - ? WHERE account_id = ?"
            );
            PreparedStatement credit = con.prepareStatement(
                "UPDATE accounts SET balance = balance + ? WHERE account_id = ?"
            );

            debit.setDouble(1, amount);
            debit.setInt(2, fromAcc);
            credit.setDouble(1, amount);
            credit.setInt(2, toAcc);
            debit.executeUpdate();
            credit.executeUpdate();
            con.commit();
            System.out.println("Transaction Successful");
            con.close();
        } catch (Exception e) {
            System.out.println("Transaction Failed");
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        transfer(1, 2, 1000);
    }
}