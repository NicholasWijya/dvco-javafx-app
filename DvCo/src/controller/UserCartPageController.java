package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import model.Cart;
import util.DatabaseConnection;
import view.UserCartPage;

public class UserCartPageController {
    private UserCartPage view;

    public UserCartPageController(UserCartPage view) {
        this.view = view;
    }

    public void loadCart(String userID) {
        String query = "SELECT msdonut.DonutName, msdonut.DonutPrice, cart.Quantity " + 
                       "FROM cart INNER JOIN msdonut ON cart.DonutID = msdonut.DonutID " +
                       "WHERE cart.UserID = ?";

        try (Connection conn = DatabaseConnection.connect()) {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, userID);
            ResultSet rs = stmt.executeQuery();

            UserCartPage.cartList.clear();
            while (rs.next()) {
                String donutName = rs.getString("DonutName");
                int donutPrice = rs.getInt("DonutPrice");
                int quantity = rs.getInt("Quantity");
                int total = donutPrice * quantity;

                UserCartPage.cartList.add(new Cart(donutName, donutPrice, quantity, total));
            }

            view.updateTableView();
            view.calculateTotalPrice();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void checkOut(Cart selectedItem, String userID) {
        if (selectedItem == null) {
            view.showAlert("Error", "No item selected for checkout.");
        } else {
            checkOutItem(selectedItem, userID);
            UserCartPage.cartList.remove(selectedItem);  // Remove the item after checkout
            view.showMessage("Success", "Checkout Success");
            view.calculateTotalPrice();
        }
    }

    public void checkOutItem(Cart item, String userID) {
        String queryTransactionHeader = "INSERT INTO transactionHeader VALUES(?,?)";
        String queryTransactionDetail = "INSERT INTO transactionDetail VALUES(?,?,?)";
        String queryDonutID = "SELECT DonutID FROM msdonut WHERE DonutName=?";
        try (Connection conn = DatabaseConnection.connect()) {
            String newTransactionID = generateNewTransactionID();

            PreparedStatement stmtDonutID = conn.prepareStatement(queryDonutID);
            stmtDonutID.setString(1, item.getDonutName());
            ResultSet rs = stmtDonutID.executeQuery();
            rs.next();

            PreparedStatement stmt1 = conn.prepareStatement(queryTransactionHeader);
            stmt1.setString(1, newTransactionID);
            stmt1.setString(2, userID);
            stmt1.executeUpdate();

            PreparedStatement stmt2 = conn.prepareStatement(queryTransactionDetail);
            stmt2.setString(1, newTransactionID);
            stmt2.setString(2, rs.getString("DonutID"));
            stmt2.setInt(3, item.getQuantity());
            stmt2.executeUpdate();

            deleteCart(userID, rs.getString("DonutID"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCart(String userID, String donutID) {
        String query = "DELETE FROM cart WHERE UserID=? AND DonutID=?";
        try (Connection conn = DatabaseConnection.connect()) {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, userID);
            stmt.setString(2, donutID);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String generateNewTransactionID() {
        try (Connection conn = DatabaseConnection.connect()) {
            if (conn != null) {
                String query = "SELECT COUNT(*) FROM transactionheader";
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query);
                if (rs.next()) {
                    int count = rs.getInt(1) + 1;
                    return "TR" + String.format("%03d", count);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
