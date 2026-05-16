package javafxapplicationproject2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class BankSystem {

    private ArrayList<Account> accounts = new ArrayList<>();

    // =========================================================
    public void insertAccount(Account account) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Insert");
        confirm.setHeaderText("Are you sure you want to insert this account?");
        confirm.setContentText("ID: " + account.getId() + "\nName: " + account.getName()
                + "\nType: " + account.getType());
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.OK) {

            accounts.add(account);

            try {
                Connection conn = DB.DBConnection();
                String sql = "INSERT INTO account (id, name, balance, type) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, account.getId());
                pst.setString(2, account.getName());
                pst.setDouble(3, account.getBalance());
                pst.setString(4, account.getType());
                int i = pst.executeUpdate();
                pst.close();
                conn.close();

                if (i > 0) {
                    new Alert(Alert.AlertType.INFORMATION, "Inserted Successfully").show();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                accounts.remove(account);
                new Alert(Alert.AlertType.ERROR, "Insert Failed").show();
            }
        }
    }

    // =========================================================
    public void DeleteAccount(String id) {

        if (id.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter ID").show();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText("Are you sure You Want To Delete This Account?");
        confirm.setContentText("This will permanently delete account with ID: " + id);
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.OK) {

            Account toDelete = null;
            for (Account acc : accounts) {
                if (acc.getId().equals(id)) {
                    toDelete = acc;
                    break;
                }
            }
            if (toDelete != null) {
                accounts.remove(toDelete);
            }

            try {
                Connection conn = DB.DBConnection();
                String sql = "DELETE FROM account WHERE id = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, id);
                int i = pst.executeUpdate();
                pst.close();
                conn.close();

                if (i > 0) {
                    new Alert(Alert.AlertType.INFORMATION, "Deleted Successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "No Account Found in DB").show();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Delete Failed").show();
            }
        }
    }

   
    // =========================================================
    public Account searchAccount(String id) {

        if (id.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter ID").show();
            return null;
        }

        for (Account acc : accounts) {
            if (acc.getId().equals(id)) {
                return acc;
            }
        }

        try (Connection conn = DB.DBConnection()) {
            String sql = "SELECT * FROM account WHERE id = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, id);
            ResultSet res = pst.executeQuery();

            if (res.next()) {
                Account acc = new Account(
                        res.getString("id"),
                        res.getString("name"),
                        res.getDouble("balance"),
                        res.getString("type")
                ) {
                };
                accounts.add(acc); 
                return acc;
            } else {
                new Alert(Alert.AlertType.INFORMATION, "No Account Found").show();
                return null;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Search Failed").show();
            return null;
        }
    }

   
    // =========================================================
    public ObservableList<Account> getAllAccounts() {

        ObservableList<Account> list = FXCollections.observableArrayList();
        accounts.clear();

        try (Connection conn = DB.DBConnection()) {
            String sql = "SELECT * FROM account";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet res = pst.executeQuery();

            while (res.next()) {
                Account acc = new Account(
                        res.getString("id"),
                        res.getString("name"),
                        res.getDouble("balance"),
                        res.getString("type")
                ) {
                };
                accounts.add(acc); 
                list.add(acc);     
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load accounts").show();
        }

        return list;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}
