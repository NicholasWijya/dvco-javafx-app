package controller;

import model.Donut;
import view.AdminHomePage;
import util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.collections.ObservableList;

public class AdminHomePageController {

	private AdminHomePage view;

	public AdminHomePageController(AdminHomePage view) {
		this.view = view;
	}

	public void getDonuts(ObservableList<Donut> donuts) {
		try (Connection conn = DatabaseConnection.connect()) {
			if (conn != null) {
				String query = "SELECT * FROM msdonut";
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				while (rs.next()) {
					donuts.add(new Donut(rs.getString("DonutID"), rs.getString("DonutName"),
							rs.getString("DonutDescription"), rs.getInt("DonutPrice")));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void addDonut(String name, String description, String priceText) {
		if (name.isEmpty()) {
			view.showAlert("Error", "Donut name cannot be empty");
			return;
		}
		if (description.isEmpty()) {
			view.showAlert("Error", "Donut description cannot be empty");
			return;
		}
		if (priceText.isEmpty()) {
			view.showAlert("Error", "Donut price cannot be empty");
			return;
		}

		try {
			int price = Integer.parseInt(priceText);

			String newID = generateNewDonutID();

			try (Connection conn = DatabaseConnection.connect()) {
				if (conn != null) {
					String query = "INSERT INTO msdonut (DonutID, DonutName, DonutDescription, DonutPrice) VALUES (?, ?, ?, ?)";
					PreparedStatement stmt = conn.prepareStatement(query);
					stmt.setString(1, newID);
					stmt.setString(2, name);
					stmt.setString(3, description);
					stmt.setInt(4, price);
					stmt.executeUpdate();
					view.setDonuts();
					view.showMessage("Success", "Donut Added Successfully");
					view.resetFields();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String generateNewDonutID() {
		try (Connection conn = DatabaseConnection.connect()) {
			if (conn != null) {
				String query = "SELECT COUNT(*) FROM msdonut";
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				if (rs.next()) {
					int count = rs.getInt(1) + 1;
					return "DN" + String.format("%03d", count);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "DN001";
	}

	public void updateDonut(Donut selected, String name, String description, String priceText) {
		if (selected == null) {
			view.showAlert("Error", "No donut selected!");
			return;
		}

		if (name.isEmpty() || description.isEmpty() || priceText.isEmpty()) {
			view.showAlert("Error", "All fields must be filled!");
			return;
		}

		try {
			int price = Integer.parseInt(priceText);

			try (Connection conn = DatabaseConnection.connect()) {
				if (conn != null) {
					String query = "UPDATE msdonut SET DonutName = ?, DonutDescription = ?, DonutPrice = ? WHERE DonutID = ?";
					PreparedStatement stmt = conn.prepareStatement(query);
					stmt.setString(1, name);
					stmt.setString(2, description);
					stmt.setInt(3, price);
					stmt.setString(4, selected.getDonutID());

					int rowsAffected = stmt.executeUpdate();

					if (rowsAffected > 0) {
						view.setDonuts();
						view.showMessage("Success", "Donut updated successfully");
						view.resetFields();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void deleteDonut(Donut selected) {
	    if (selected == null) {
	        view.showAlert("Error", "No donut selected!");
	        return;
	    }

	    try (Connection conn = DatabaseConnection.connect()) {
	        if (conn != null) {
	            String deleteCartQuery = "DELETE FROM cart WHERE DonutID = ?";
	            try (PreparedStatement stmt = conn.prepareStatement(deleteCartQuery)) {
	                stmt.setString(1, selected.getDonutID());
	                stmt.executeUpdate();
	            }

	            String deleteTransactionDetailQuery = "DELETE FROM transactiondetail WHERE DonutID = ?";
	            try (PreparedStatement stmt = conn.prepareStatement(deleteTransactionDetailQuery)) {
	                stmt.setString(1, selected.getDonutID());
	                stmt.executeUpdate();
	            }

	            String deleteDonutQuery = "DELETE FROM msdonut WHERE DonutID = ?";
	            try (PreparedStatement stmt = conn.prepareStatement(deleteDonutQuery)) {
	                stmt.setString(1, selected.getDonutID());
	                int rowsAffected = stmt.executeUpdate();
	                if (rowsAffected > 0) {
	                    view.setDonuts();
	                    view.showMessage("Success", "Donut deleted successfully");
	                    view.resetFields();
	                }
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}



	public String getUserNameByID(String userID) {
		String username = "";
		try (Connection conn = DatabaseConnection.connect()) {
			if (conn != null) {
				String query = "SELECT Username FROM msuser WHERE UserID = ?";
				PreparedStatement stmt = conn.prepareStatement(query);
				stmt.setString(1, userID);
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
