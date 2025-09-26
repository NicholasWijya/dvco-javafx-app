package controller;

import javafx.scene.control.*;
import javafx.stage.Stage;
import util.DatabaseConnection;
import view.LoginPage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RegisterController {

    private static int userIndex = 0;

    public void handleRegister(Stage primaryStage, TextField tfUsername, TextField tfEmail, PasswordField pfPassword,
                               PasswordField pfConfirmPassword, Spinner<Integer> spAge, RadioButton rbMale, RadioButton rbFemale,
                               ComboBox<String> cbCountry, TextField tfPhoneNumber, CheckBox cbAgree) {

        if (!validateForm(tfUsername, tfEmail, pfPassword, pfConfirmPassword, spAge, tfPhoneNumber, cbAgree))
            return;

        try (Connection conn = DatabaseConnection.connect()) {
            String queryCount = "SELECT COUNT(*) FROM msuser";
            PreparedStatement stmtCount = conn.prepareStatement(queryCount);
            ResultSet rs = stmtCount.executeQuery();
            if (rs.next()) {
                userIndex = rs.getInt(1) + 1;
            }

            String query = "INSERT INTO msuser (UserID, Username, Email, Password, Age, Gender, Country, PhoneNumber, Role) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, generateUserId());
            stmt.setString(2, tfUsername.getText());
            stmt.setString(3, tfEmail.getText());
            stmt.setString(4, pfPassword.getText());
            stmt.setInt(5, spAge.getValue());
            stmt.setString(6, rbMale.isSelected() ? "Male" : "Female");
            stmt.setString(7, cbCountry.getValue());
            stmt.setString(8, tfPhoneNumber.getText());
            stmt.setString(9, "User");
            stmt.executeUpdate();

            showAlert(Alert.AlertType.INFORMATION, "Success", "Registration successful!");
            LoginPage loginPage = new LoginPage();
            loginPage.start(primaryStage);
        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to connect to the database.");
        }
    }

    private boolean validateForm(TextField username, TextField email, PasswordField password,
                                 PasswordField confirmPassword, Spinner<Integer> age, TextField phoneNumber, CheckBox terms) {

        if (username.getText().isEmpty() || email.getText().isEmpty() || password.getText().isEmpty()
                || confirmPassword.getText().isEmpty() || phoneNumber.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "All fields must be filled.");
            return false;
        }
        
        if (username.getText().length() < 3 || username.getText().length() > 15) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Username must be between 3 to 15 characters.");
            return false;
        }
        
        if (!email.getText().endsWith("@gmail.com")) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Email must end with '@gmail.com'.");
            return false;
        }
        
        if (!password.getText().matches(".*[A-Za-z].*") || !password.getText().matches(".*[0-9].*")) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Password must be alphanumeric.");
            return false;
        }

        if (!password.getText().equals(confirmPassword.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Passwords do not match.");
            return false;
        }

        if (age.getValue() <= 13) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Age must be older than 13 years.");
            return false;
        }
        
        if (phoneNumber.getText().length() >= 15) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Phone number must be less than 15 characters.");
            return false;
        }

        if (!terms.isSelected()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "You must agree to the terms and conditions.");
            return false;
        }

        return true;
    }

    private String generateUserId() {
        return "US" + String.format("%03d", userIndex);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
