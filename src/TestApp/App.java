package TestApp;

import Controller.Controller;
import javafx.application.Application;
import javafx.stage.Stage;

public abstract class App {
    // Main screen setup
    public abstract void start(Stage primaryStage);

    public static void main(String[] args) {

        Application.launch(Gui.class);

    }
}


