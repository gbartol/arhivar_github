package org.example;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
