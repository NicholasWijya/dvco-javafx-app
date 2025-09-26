package main;

import javafx.application.Application;
import javafx.stage.Stage;
import view.AdminHomePage;
import view.LoginPage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        LoginPage loginPage = new LoginPage();
        loginPage.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

