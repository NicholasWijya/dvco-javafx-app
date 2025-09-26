package controller;

import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import util.DatabaseConnection;
import view.AdminHomePage;
import view.RegisterPage;
import view.UserHomePage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

	public void handleLogin(Stage primaryStage, TextField tfEmail, PasswordField pfPassword) {
	    String email = tfEmail.getText();
	    String password = pfPassword.getText();

	    if (email.isEmpty() || password.isEmpty()) {
	        showAlert(Alert.AlertType.ERROR, "Validation Error", "All fields must be filled.");
	        return;
	    }

	    try (Connection conn = DatabaseConnection.connect()) {
	        if (conn == null) {
	            showAlert(Alert.AlertType.ERROR, "Error", "Database connection failed.");
	            return;
	        }

	        String query = "SELECT * FROM msuser WHERE Email = ? AND Password = ?";

	        PreparedStatement stmt = conn.prepareStatement(query);
	        stmt.setString(1, email);
	        stmt.setString(2, password);
	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {
	            String userId = rs.getString("UserID");
	            String role = rs.getString("Role"); 
	            String username = rs.getString("Username");

	            if (role.equalsIgnoreCase("admin")) {
	                new AdminHomePage().showAdminHomePage(primaryStage, userId, username);
	            } else {
	                new UserHomePage().showUserHomePage(primaryStage, userId, username);
	            }
	        } else {
	            showAlert(Alert.AlertType.ERROR, "Login Failed", "Wrong credentials");
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	        showAlert(Alert.AlertType.ERROR, "Error", "Database operation failed.");
	    }
	}


	public void handleRegisterNavigation(Stage primaryStage) {
		RegisterPage registerPage = new RegisterPage();
		registerPage.showRegisterPage(primaryStage);
	}

	private void showAlert(Alert.AlertType type, String title, String message) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setContentText(message);
		alert.showAndWait();
	}
}
