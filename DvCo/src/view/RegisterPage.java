package view;

import controller.RegisterController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class RegisterPage {

    public static void showRegisterPage(Stage primaryStage) {

        MenuBar menuBar = new MenuBar();
        Menu menuNavigate = new Menu("Menu");
        MenuItem menuLogin = new MenuItem("Login");
        MenuItem menuRegister = new MenuItem("Register");

        menuRegister.setDisable(true);

        menuLogin.setOnAction(e -> new LoginPage().start(primaryStage));
        menuNavigate.getItems().addAll(menuLogin, menuRegister);
        menuBar.getMenus().add(menuNavigate);

        Label lblTitle = new Label("REGISTER");
        lblTitle.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #333333;");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        TextField tfUsername = createInputField();
        TextField tfEmail = createInputField();
        PasswordField pfPassword = createPasswordField();
        PasswordField pfConfirmPassword = createPasswordField();
        Spinner<Integer> spAge = new Spinner<>(1, 120, 18);
        spAge.setPrefWidth(80);

        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton rbMale = new RadioButton("Male");
        RadioButton rbFemale = new RadioButton("Female");
        rbMale.setToggleGroup(genderGroup);
        rbFemale.setToggleGroup(genderGroup);
        HBox genderBox = new HBox(10, rbMale, rbFemale);
        genderBox.setAlignment(Pos.CENTER_LEFT);

        ComboBox<String> cbCountry = new ComboBox<>();
        cbCountry.getItems().addAll("Indonesia", "Malaysia", "Singapore");
        cbCountry.setPrefWidth(300);

        TextField tfPhoneNumber = createInputField();
        CheckBox cbAgree = new CheckBox("Agree to terms and conditions");

        Button btnRegister = new Button("Register");
        btnRegister.setPrefWidth(100);

        HBox btnBox = new HBox(10, btnRegister);
        btnBox.setAlignment(Pos.CENTER_RIGHT);

        grid.add(new Label("Username"), 0, 0);
        grid.add(new Label(":"), 1, 0);
        grid.add(tfUsername, 2, 0);

        grid.add(new Label("Email"), 0, 1);
        grid.add(new Label(":"), 1, 1);
        grid.add(tfEmail, 2, 1);

        grid.add(new Label("Password"), 0, 2);
        grid.add(new Label(":"), 1, 2);
        grid.add(pfPassword, 2, 2);

        grid.add(new Label("Confirm Password"), 0, 3);
        grid.add(new Label(":"), 1, 3);
        grid.add(pfConfirmPassword, 2, 3);

        grid.add(new Label("Age"), 0, 4);
        grid.add(new Label(":"), 1, 4);
        grid.add(spAge, 2, 4);

        grid.add(new Label("Gender"), 0, 5);
        grid.add(new Label(":"), 1, 5);
        grid.add(genderBox, 2, 5);

        grid.add(new Label("Country"), 0, 6);
        grid.add(new Label(":"), 1, 6);
        grid.add(cbCountry, 2, 6);

        grid.add(new Label("Phone Number"), 0, 7);
        grid.add(new Label(":"), 1, 7);
        grid.add(tfPhoneNumber, 2, 7);

        grid.add(cbAgree, 2, 8);
        grid.add(btnBox, 2, 9); 

        Label lblAlreadyHaveAccount = new Label("Already have an account?");
        Hyperlink signInLink = new Hyperlink("Sign in!");
        signInLink.setStyle("-fx-text-fill: blue; -fx-font-weight: bold;");
        signInLink.setOnAction(e -> new LoginPage().start(primaryStage));  

        HBox signInBox = new HBox(5, lblAlreadyHaveAccount, signInLink);
        signInBox.setAlignment(Pos.CENTER);

        VBox formLayout = new VBox(15, lblTitle, grid, signInBox);
        formLayout.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setCenter(formLayout);
        root.setStyle("-fx-background-color: #f7f7f7;");

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Dv.CO | Register");
        primaryStage.show();

        RegisterController controller = new RegisterController();
        btnRegister.setOnAction(e -> controller.handleRegister(primaryStage, tfUsername, tfEmail, pfPassword,
                pfConfirmPassword, spAge, rbMale, rbFemale, cbCountry, tfPhoneNumber, cbAgree));
    }

    private static TextField createInputField() {
        TextField field = new TextField();
        field.setPrefWidth(300);
        return field;
    }

    private static PasswordField createPasswordField() {
        PasswordField field = new PasswordField();
        field.setPrefWidth(300);
        return field;
    }
}

