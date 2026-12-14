package com.example.zerogaspi;

import com.example.zerogaspi.vue.LoginView;
import javafx.application.Application;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("ZeroGaspi City");
        stage.setWidth(1050);
        stage.setHeight(680);
        new LoginView(stage).afficher();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
