package view;

import controller.LoginController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginPage {

	private TextField tfEmail;
	private PasswordField pfPassword;
	private Stage primaryStage;

	public void start(Stage primaryStage) {
		this.primaryStage = primaryStage;

		Label lblTitle = new Label("LOGIN");
		lblTitle.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #333333;");
		lblTitle.setAlignment(Pos.CENTER);

		tfEmail = createInputField();
		pfPassword = createPasswordField();

		Label lblSignUp = new Label("Don't have an account?");
		Hyperlink signUpLink = new Hyperlink("Sign up!");
		signUpLink.setStyle("-fx-text-fill: blue; -fx-font-weight: bold;");
		HBox signUpBox = new HBox(5, lblSignUp, signUpLink);
		signUpBox.setAlignment(Pos.CENTER);

		// Atur margin untuk mengatur jarak
		signUpBox.setPadding(new Insets(10, 0, 0, 0)); // Hanya margin atas untuk mengurangi jarak

		Button btnLogin = new Button("Login");
		btnLogin.setStyle("-fx-text-fill: black;");

		HBox buttonBox = new HBox(btnLogin);
		buttonBox.setAlignment(Pos.CENTER_RIGHT);
		buttonBox.setPadding(new Insets(10, 0, 0, 0));

		GridPane formGrid = new GridPane();
		formGrid.setHgap(10);
		formGrid.setVgap(10);
		formGrid.setPadding(new Insets(30));
		formGrid.setAlignment(Pos.CENTER);

		formGrid.add(lblTitle, 0, 0, 3, 1);
		GridPane.setHalignment(lblTitle, javafx.geometry.HPos.CENTER);

		formGrid.add(createLabel("Email"), 0, 1);
		formGrid.add(new Label(":"), 1, 1);
		formGrid.add(tfEmail, 2, 1);
		formGrid.add(createLabel("Password"), 0, 2);
		formGrid.add(new Label(":"), 1, 2);
		formGrid.add(pfPassword, 2, 2);
		formGrid.add(buttonBox, 2, 3);
		formGrid.add(signUpBox, 0, 4, 3, 1);

		MenuBar menuBar = new MenuBar();
		Menu menuNavigate = new Menu("Menu");
		MenuItem menuLogin = new MenuItem("Login");
		MenuItem menuRegister = new MenuItem("Register");

		menuLogin.setDisable(true);
		menuRegister.setOnAction(e -> new RegisterPage().showRegisterPage(primaryStage));
		menuNavigate.getItems().addAll(menuLogin, menuRegister);
		menuBar.getMenus().add(menuNavigate);

		BorderPane root = new BorderPane();
		root.setTop(menuBar);
		root.setCenter(formGrid);
		root.setStyle("-fx-background-color: #f7f7f7;");

		Scene scene = new Scene(root, 800, 600);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Dv.CO | Login");
		primaryStage.show();

		LoginController controller = new LoginController();
		btnLogin.setOnAction(e -> controller.handleLogin(primaryStage, tfEmail, pfPassword));
		signUpLink.setOnAction(e -> controller.handleRegisterNavigation(primaryStage));
	}

	private TextField createInputField() {
		TextField inputField = new TextField();
		inputField.setPrefWidth(300);
		return inputField;
	}

	private PasswordField createPasswordField() {
		PasswordField passwordField = new PasswordField();
		passwordField.setPrefWidth(300);
		return passwordField;
	}

	private Label createLabel(String text) {
		Label label = new Label(text);
		label.setStyle("-fx-font-size: 16px; -fx-text-fill: #555555;");
		label.setPrefWidth(100);
		return label;
	}
}
