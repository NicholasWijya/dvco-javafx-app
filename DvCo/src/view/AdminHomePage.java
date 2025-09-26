package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Donut;
import controller.AdminHomePageController;
import javafx.scene.text.Font;

public class AdminHomePage {

	private TableView<Donut> table;
	private TextField nameField, priceField;
	private TextArea descriptionField;
	private ObservableList<Donut> donuts;
	private AdminHomePageController controller;

	public AdminHomePage() {
		this.controller = new AdminHomePageController(this);
	}

	public void showAdminHomePage(Stage primaryStage, String userId, String username) {
		String sessionUser = userId; 
		String userName = username;
		
		MenuBar menuBar = new MenuBar();
		Menu accountMenu = new Menu("Logout");
		MenuItem logoutItem = new MenuItem("Logout");
		accountMenu.getItems().add(logoutItem);
		menuBar.getMenus().add(accountMenu);

        Label welcomeLabel = new Label("Hello, " + userName);
		welcomeLabel.setFont(Font.font("Arial", 24));
		welcomeLabel.setStyle("-fx-font-weight: bold;");

		Label activeDonutLabel = new Label("Active Donut:");
		Label donutNameLabel = new Label("Donut Name");
		donutNameLabel.setStyle("-fx-font-weight: bold;");
		Label donutDescLabel = new Label("Donut Description");
		donutDescLabel.setStyle("-fx-font-weight: bold;");
		Label donutPriceLabel = new Label("Donut Price");
		donutPriceLabel.setStyle("-fx-font-weight: bold;");

		table = new TableView<>();
		TableColumn<Donut, String> idColumn = new TableColumn<>("ID");
		idColumn.setCellValueFactory(new PropertyValueFactory<>("donutID"));
		idColumn.setPrefWidth(100);

		TableColumn<Donut, String> nameColumn = new TableColumn<>("Name");
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("donutName"));
		nameColumn.setPrefWidth(200);

		TableColumn<Donut, String> descriptionColumn = new TableColumn<>("Description");
		descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("donutDescription"));
		descriptionColumn.setPrefWidth(300);

		TableColumn<Donut, Integer> priceColumn = new TableColumn<>("Price");
		priceColumn.setCellValueFactory(new PropertyValueFactory<>("donutPrice"));
		priceColumn.setPrefWidth(100);

		table.getColumns().addAll(idColumn, nameColumn, descriptionColumn, priceColumn);
		table.setPrefHeight(250);
		table.setPrefWidth(700);
		table.setOnMouseClicked(e -> {
			Donut selectedDonut = table.getSelectionModel().getSelectedItem();
			if (selectedDonut != null) {
				nameField.setText(selectedDonut.getDonutName());
				descriptionField.setText(selectedDonut.getDonutDescription());
				priceField.setText(String.valueOf(selectedDonut.getDonutPrice()));
			}
		});

		nameField = new TextField();
		nameField.setPrefWidth(500);
		priceField = new TextField();
		priceField.setPrefWidth(500);
		descriptionField = new TextArea();
		descriptionField.setPrefSize(500, 60);

		Button addButton = new Button("Add Donut");
		Button updateButton = new Button("Update Donut");
		Button deleteButton = new Button("Delete Donut");
		FlowPane buttonPane = new FlowPane(addButton, updateButton, deleteButton);
		buttonPane.setHgap(10);

		addButton.setOnAction(
				e -> controller.addDonut(nameField.getText(), descriptionField.getText(), priceField.getText()));
		updateButton.setOnAction(e -> controller.updateDonut(table.getSelectionModel().getSelectedItem(),
				nameField.getText(), descriptionField.getText(), priceField.getText()));
		deleteButton.setOnAction(e -> {
			Donut selectedDonut = table.getSelectionModel().getSelectedItem();
			controller.deleteDonut(selectedDonut);
		});
		
		logoutItem.setOnAction(e -> {
			LoginPage loginPage = new LoginPage();
			loginPage.start(primaryStage);
		});
		
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));

        grid.add(welcomeLabel, 0, 0, 2, 1);
        GridPane.setMargin(welcomeLabel, new Insets(0, 0, 10, 0));

        grid.add(activeDonutLabel, 0, 1, 2, 1);
        GridPane.setMargin(activeDonutLabel, new Insets(10, 0, 10, 0));

        grid.add(table, 0, 2, 2, 1);
        GridPane.setMargin(table, new Insets(0, 0, 10, 0));

        grid.add(donutNameLabel, 0, 3);
        GridPane.setMargin(donutNameLabel, new Insets(10, 0, 0, 0));

        grid.add(nameField, 0, 4);

        grid.add(donutDescLabel, 0, 5);
        GridPane.setMargin(donutDescLabel, new Insets(10, 0, 0, 0));

        grid.add(descriptionField, 0, 6);

        grid.add(donutPriceLabel, 0, 7);
        GridPane.setMargin(donutPriceLabel, new Insets(10, 0, 0, 0));

        grid.add(priceField, 0, 8);
        
        grid.add(buttonPane, 0, 9, 2, 1);
        GridPane.setMargin(buttonPane, new Insets(10, 0, 0, 0));

		VBox root = new VBox(menuBar, grid);

		Scene scene = new Scene(root, 800, 600);
		
	    primaryStage.setScene(scene);
	    primaryStage.setTitle("Dv.Co | Home (Admin)");
	    primaryStage.show();
		setDonuts();
	}

	public void setDonuts() {
		donuts = FXCollections.observableArrayList();
		controller.getDonuts(donuts);
		table.setItems(donuts);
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

	public void resetFields() {
	    nameField.clear();
	    priceField.clear();
	    descriptionField.clear();
	}


}
