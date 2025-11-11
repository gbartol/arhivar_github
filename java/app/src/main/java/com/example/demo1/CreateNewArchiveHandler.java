package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

public class CreateNewArchiveHandler implements EventHandler<ActionEvent> {

    private final Stage stage;

    public CreateNewArchiveHandler(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void handle(ActionEvent actionEvent) {

        ArchiveEditorScene.create(stage, "Create New Archive");
    }
}
