package view;

import java.sql.ResultSet;
import java.sql.SQLException;

import controller.UserHomePageController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Spinner;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.Donut;

public class UserHomePage {
	private UserHomePageController controller;
	private ObservableList<Donut> donuts;
	ListView<String> listView;
	ObservableList<String> donutNames;
	
	private Label donutNameLabel;
	private Label donutDescriptionLabel;
	private Label donutPriceLabel;
	private Spinner<Integer> donutQuantitySpinner = new Spinner<>(1, 999, 0);
	private Button btnAddCart = new Button("Add to cart");
	
	private String donutID;

	public UserHomePage() {
		this.controller = new UserHomePageController(this);
	}
	
	public void showUserHomePage(Stage stage, String userId, String username) {
		
		String sessionUser = userId; 
		String userName = username;
		
		BorderPane layout = new BorderPane();
		
		MenuBar menuBar = new MenuBar();
		Menu dashboard = new Menu("Dashboard");
		MenuItem home = new MenuItem("Home");
		MenuItem cart = new MenuItem("Cart");
		home.setDisable(true);
        cart.setOnAction(e -> {
            UserCartPage userCartPage = new UserCartPage();
            userCartPage.showUserCartPage(stage, userId, userName);
        });;
		dashboard.getItems().addAll(home, cart);
		
		
		Menu logout = new Menu("Logout");
		MenuItem logoutItem = new MenuItem("Logout");
		logout.getItems().addAll(logoutItem);
        logoutItem.setOnAction(e -> {
            LoginPage loginPage = new LoginPage();
            loginPage.start(stage);
        });
        
		menuBar.getMenus().addAll(dashboard, logout); 

		Label welcomeLabel = new Label("Hello, " + userName);
		welcomeLabel.setFont(Font.font("Arial", 24));
		welcomeLabel.setStyle("-fx-font-weight: bold;");
		
		Label activeDonutLabel = new Label("Active Donut:");
		
		listView = new ListView<>();
		getDonut();
		
		
		donutNameLabel = new Label();
		donutNameLabel.setFont(Font.font("Arial", 24));
		donutNameLabel.setStyle("-fx-font-weight: bold;");
		
		donutDescriptionLabel = new Label();
		donutDescriptionLabel.setFont(Font.font("Arial", 14));
		
		donutPriceLabel = new Label();
		donutPriceLabel.setFont(Font.font("Arial", 14));
		donutPriceLabel.setStyle("-fx-font-weight: bold;");
		
		donutQuantitySpinner.setVisible(false); 
		btnAddCart.setVisible(false);  
		
		
        btnAddCart.setOnAction(e -> {
            controller.addCart(sessionUser, donutID, donutQuantitySpinner.getValue());
        }); 
		
		
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		
		grid.add(welcomeLabel, 0, 0);
        GridPane.setMargin(welcomeLabel, new Insets(0, 0, 10, 0));
        
		grid.add(activeDonutLabel, 0, 1);
        GridPane.setMargin(activeDonutLabel, new Insets(10, 0, 10, 0));
		grid.add(new HBox(10, listView, new VBox(20, donutNameLabel, donutDescriptionLabel, donutPriceLabel, donutQuantitySpinner, btnAddCart)), 0, 3);
		 
		
		VBox root = new VBox(menuBar, grid);
		
		Scene scene = new Scene(root, 800, 600);
		stage.setScene(scene);
		stage.setTitle("Dv.CO | Home (User)");
		stage.show();
	}
	
	
	public void getDonut() {
		donuts = FXCollections.observableArrayList();
		controller.loadDonut(donuts);
		
		donutNames = FXCollections.observableArrayList();
		
		for (Donut donut : donuts) {
            donutNames.add(donut.getDonutName());
        }
		
		listView.setItems(donutNames);
		listView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                	showDetailDonut(newValue);
                }
        });
		
	}
	
	public void showDetailDonut(String donutName) {
		ResultSet rs; 
		try {
			rs = controller.showDetailDonut(donutName);
			rs.next();
			
			donutID = rs.getString("DonutID");
			
			donutNameLabel.setText(rs.getString("DonutName"));
			donutDescriptionLabel.setText(rs.getString("DonutDescription"));   
			donutPriceLabel.setText("Rp. " + String.valueOf(rs.getInt("DonutPrice")));
			donutQuantitySpinner.setVisible(true);  
			btnAddCart.setVisible(true);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	

}
