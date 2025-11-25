package com.example.tableview33;

/*
App med to modelklasser (Person med 0 til mange adresser).
Javafx GUI med to tableviews/listviews og tilhørende events for at oprette og redigere.
Brug af serializable til at indlæse og gemme objekter.
EK nov 2025
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class TableViewEksempel extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TableViewEksempel.class.getResource("tableview.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 440);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        // Sæt gem op ved luk, således at data gemmes.
        // Metoden gemData ligger på controlleren, så vi finder først controllerobjektet.
        TableviewController controller = (TableviewController) fxmlLoader.getController();
        stage.setOnCloseRequest(event -> {
            try {
                controller.gemData();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

    }

    public static void main(String[] args) {
        launch();
    }
}