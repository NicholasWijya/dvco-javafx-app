package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.ObservableList;
import model.Cart;
import model.Donut;
import util.DatabaseConnection;
import view.UserCartPage;
import view.UserHomePage;

public class UserHomePageController {
	private UserHomePage view;

	public UserHomePageController(UserHomePage view) {
		this.view = view;
	}

	public void loadDonut(ObservableList<Donut> donut) {
		try (Connection conn = DatabaseConnection.connect()) {
			if (conn != null) {
				String query = "SELECT * FROM msdonut";
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				while (rs.next()) {
					donut.add(new Donut(rs.getString("DonutID"), rs.getString("DonutName"),
							rs.getString("DonutDescription"), rs.getInt("DonutPrice")));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultSet showDetailDonut(String donutName) throws SQLException {
		String query = "SELECT DonutID, DonutName, DonutDescription, DonutPrice FROM msdonut WHERE DonutName=?";
		ResultSet rs = null;

		Connection conn = DatabaseConnection.connect();
		PreparedStatement stmt = conn.prepareStatement(query);
		stmt.setString(1, donutName);
		rs = stmt.executeQuery();

		return rs;
	}

	public void addCart(String userID, String donutID, int quantity) {
		String queryInsert = "INSERT INTO cart VALUES(?,?,?)";
		String queryUpdate = "UPDATE cart SET quantity=? WHERE UserID=? AND DonutID=?";
		String queryValidation = "SELECT UserID, DonutID, Quantity FROM cart";

		try (Connection conn = DatabaseConnection.connect()) {
			PreparedStatement stmtValidation = conn.prepareStatement(queryValidation);
			ResultSet rs = stmtValidation.executeQuery();

			Boolean isDuplicate = false;
			int quantityDB = 0;
			while (rs.next()) {
				String flag1 = rs.getString("UserID") + rs.getString("DonutID");
				String flag2 = userID + donutID;
				if (flag1.equals(flag2)) {
					isDuplicate = true;
					quantityDB = rs.getInt("Quantity");
				}
			}

			if (isDuplicate) {
				PreparedStatement stmtUpdate = conn.prepareStatement(queryUpdate);
				stmtUpdate.setInt(1, quantity + quantityDB);
				stmtUpdate.setString(2, userID);
				stmtUpdate.setString(3, donutID);
				stmtUpdate.executeUpdate();
			} else {
				PreparedStatement stmtInsert = conn.prepareStatement(queryInsert);
				stmtInsert.setString(1, userID);
				stmtInsert.setString(2, donutID);
				stmtInsert.setInt(3, quantity);
				stmtInsert.executeUpdate();
			}

			String queryCart = "SELECT DonutName, DonutPrice, Quantity FROM cart c INNER JOIN msdonut ON c.DonutID = msdonut.DonutID WHERE UserID=? AND c.DonutID=?";
			PreparedStatement stmtCart = conn.prepareStatement(queryCart);
			stmtCart.setString(1, userID);
			stmtCart.setString(2, donutID);
			ResultSet rs2 = stmtCart.executeQuery();

			while (rs2.next()) {

				boolean isDuplicate2 = false;
				for (Cart cart : UserCartPage.cartList) {
					if (cart.getDonutName().equals(rs2.getString("DonutName"))) {
						isDuplicate2 = true;

						int quantityUpdate = cart.getQuantity() + quantity;
						cart.setQuantity(quantityUpdate);
						cart.setTotal(quantityUpdate * cart.getDonutPrice());

						break;
					}
				}

				if (!isDuplicate2) {
					UserCartPage.cartList.add(new Cart(rs2.getString("DonutName"), rs2.getInt("DonutPrice"),
							rs2.getInt("Quantity"), rs2.getInt("DonutPrice") * rs2.getInt("Quantity")));
				}

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public String getUserNameByID(String userId) {
		String username = "";
		try (Connection conn = DatabaseConnection.connect()) {
			if (conn != null) {
				String query = "SELECT Username FROM msuser WHERE UserID = ?";
				PreparedStatement stmt = conn.prepareStatement(query);
				stmt.setString(1, userId);
				ResultSet rs = stmt.executeQuery();

				if (rs.next()) {
					username = rs.getString("Username");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return username;
	}
}
