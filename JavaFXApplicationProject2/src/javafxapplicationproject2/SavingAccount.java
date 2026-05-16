package javafxapplicationproject2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.scene.control.Alert;

public class SavingAccount extends Account implements BankOperations {

    public SavingAccount(String id, String name, double balance) {
        super(id, name, balance, "Saving");
    }

    public SavingAccount() {
        super();
    }

    @Override
    public void deposit(String id, String amountText) {
        if (!Validation.isValidFields(id, amountText)) {
            new Alert(Alert.AlertType.ERROR, "Invalid input").show();
            return;
        }

        double amount = Double.parseDouble(amountText);

        try (Connection conn = DB.DBConnection()) {
            PreparedStatement pst = conn.prepareStatement("SELECT balance FROM account WHERE id=?");
            pst.setString(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance") + amount;
                PreparedStatement up = conn.prepareStatement("UPDATE account SET balance=? WHERE id=?");
                up.setDouble(1, balance);
                up.setString(2, id);
                up.executeUpdate();
                new Alert(Alert.AlertType.INFORMATION, "Deposit done: " + balance).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void withdraw(String id, String amountText) {
        if (!Validation.isValidFields(id, amountText)) {
            new Alert(Alert.AlertType.ERROR, "Invalid input").show();
            return;
        }

        double amount = Double.parseDouble(amountText);

        try (Connection conn = DB.DBConnection()) {
            PreparedStatement pst = conn.prepareStatement("SELECT balance FROM account WHERE id=?");
            pst.setString(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");

                if (balance < amount) {
                    new Alert(Alert.AlertType.ERROR, "Not enough balance").show();
                    return;
                }

                balance -= amount;
                PreparedStatement up = conn.prepareStatement("UPDATE account SET balance=? WHERE id=?");
                up.setDouble(1, balance);
                up.setString(2, id);
                up.executeUpdate();
                new Alert(Alert.AlertType.INFORMATION, "Withdraw done: " + balance).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
