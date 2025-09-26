package view;

import controller.UserCartPageController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.Cart;

public class UserCartPage {
    private UserCartPageController controller;
    private TableView<Cart> table;
    public static ObservableList<Cart> cartList = FXCollections.observableArrayList();

    private Label totalPriceLabel;

    public UserCartPage() {
        this.controller = new UserCartPageController(this);
    }

    public void showUserCartPage(Stage stage, String userId, String username) {
        String sessionUser = userId;
        String userName = username;

        MenuBar menuBar = new MenuBar();
        Menu dashboard = new Menu("Dashboard");
        MenuItem home = new MenuItem("Home");
        MenuItem cart = new MenuItem("Cart");
        cart.setDisable(true);
        home.setOnAction(e -> {
            UserHomePage userHomePage = new UserHomePage();
            userHomePage.showUserHomePage(stage, userId, userName);
        });
        dashboard.getItems().addAll(home, cart);

        Menu logout = new Menu("Logout");
        MenuItem logoutItem = new MenuItem("Logout");
        logout.getItems().addAll(logoutItem);
        logoutItem.setOnAction(e -> {
            LoginPage loginPage = new LoginPage();
            loginPage.start(stage);
        });

        menuBar.getMenus().addAll(dashboard, logout);

        Label yourCartLabel = new Label("Your Cart");
        yourCartLabel.setFont(Font.font("Arial", 24));
        yourCartLabel.setStyle("-fx-font-weight: bold;");

        table = new TableView<>();
        TableColumn<Cart, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("DonutName"));
        nameColumn.setPrefWidth(200);

        TableColumn<Cart, String> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("DonutPrice"));
        priceColumn.setPrefWidth(150);

        TableColumn<Cart, String> quantityColumn = new TableColumn<>("Quantity");
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("Quantity"));
        quantityColumn.setPrefWidth(100);

        TableColumn<Cart, String> totalColumn = new TableColumn<>("Total");
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("Total"));
        totalColumn.setPrefWidth(150);

        table.getColumns().addAll(nameColumn, priceColumn, quantityColumn, totalColumn);
        table.setItems(cartList);

        totalPriceLabel = new Label();
        calculateTotalPrice();  // Initialize the total price
        totalPriceLabel.setFont(Font.font("Arial", 14));
        totalPriceLabel.setStyle("-fx-font-weight: bold;");

        Button btnCheckOut = new Button("Checkout");
        btnCheckOut.setOnAction(e -> {
            Cart selectedItem = table.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                controller.checkOut(selectedItem, sessionUser);
            } else {
                showAlert("Error", "No item selected for checkout.");
            }
        });

        table.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            calculateTotalPrice(); 
        });

        VBox centerLabel1 = centerVBox(yourCartLabel);
        VBox centerLabel2 = centerVBox(totalPriceLabel);
        VBox centerButton1 = centerVBox(btnCheckOut);

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
        grid.add(centerLabel1, 0, 1);
        grid.add(table, 0, 2);
        grid.add(centerLabel2, 0, 3);
        grid.add(centerButton1, 0, 4);

        VBox root = new VBox(menuBar, grid);

        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Dv.Co | Cart");
        stage.show();

        controller.loadCart(sessionUser);
    }

    public void updateTableView() {
        table.setItems(cartList);
    }

    private VBox centerVBox(Label label) {
        VBox centerVBox = new VBox(label);
        centerVBox.setAlignment(Pos.CENTER);
        return centerVBox;
    }

    private VBox centerVBox(Button button) {
        VBox centerVBox = new VBox(button);
        centerVBox.setAlignment(Pos.CENTER);
        return centerVBox;
    }

    public void calculateTotalPrice() {
        Cart selectedItem = table.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            int totalPrice = selectedItem.getQuantity() * selectedItem.getDonutPrice();
            totalPriceLabel.setText("Rp. " + totalPrice);
        } else {
            int totalPrice = 0;
            for (Cart cart : cartList) {
                totalPrice += cart.getQuantity() * cart.getDonutPrice();
            }
            totalPriceLabel.setText("Rp. " + totalPrice);
        }
    }

    public void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.show();
    }

    public void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.show();
    }
}