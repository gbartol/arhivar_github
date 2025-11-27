package com.example.demo1;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import java.awt.Desktop;


public class MainScene extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        //Scene scene = new Scene(fxmlLoader.load(), 320, 240);

    //Top menu
        TopMenu izbornik = new TopMenu();
        izbornik.getOpen().setOnAction(new OpenArchiveHandler(stage));


    //Buttons
        //Open
        Button open = new Button("Open");
        open.setMaxSize(200, 400);
        open.setOnAction(new OpenArchiveHandler(stage));
        //Create new
        Button createNew = new Button("Create new");
        createNew.setMaxSize(200, 400);
        createNew.setOnAction(new CreateNewArchiveHandler(stage));

    //VBox
        //Initialization
        VBox vBox = new VBox(izbornik, open, createNew);
        //Design
        VBox.setMargin(open, new Insets(20,20,40,20));
        VBox.setMargin(createNew, new Insets(20,20,20,20));
        vBox.setAlignment(Pos.BASELINE_CENTER);
    //Scene
        //Initialization
        Scene scene = new Scene(vBox, 500, 300);
    //Stage
        //Properties
        stage.setTitle("Arhivar");
        stage.setScene(scene);
        stage.show();

    }

    private void openFile(File file) {
        try {
            Desktop.getDesktop().open(file);
        } catch (IOException ex) {
            Logger.getLogger(
                    MainScene.class.getName()).log(
                    Level.SEVERE, null, ex
            );
        }
    }
}
