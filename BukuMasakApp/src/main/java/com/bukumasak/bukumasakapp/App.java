package com.bukumasak.bukumasakapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        // Load FXML file
        Parent root = FXMLLoader.load(
            getClass().getResource("/com/bukumasak/view/ResepView.fxml")
        );
        
        // Buat scene
        Scene scene = new Scene(root);
        
        // Set stage
        stage.setTitle("Buku Masak - Aplikasi Resep Masakan");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}