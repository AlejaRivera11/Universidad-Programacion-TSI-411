package com.uniajc.mvc;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.application.Application;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loaderProf = new FXMLLoader(getClass().getResource("/views/Menu.fxml"));
        Stage stageProf = new Stage();
        stageProf.setScene(new Scene(loaderProf.load()));
        stageProf.setTitle("Menu");
        stageProf.show();


    }

    public static void main(String[] args)  {
        launch();
    }
}
