package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;

public class RemoveHandler implements EventHandler<ActionEvent> {

    private final Stage stage;

    public RemoveHandler(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        ArchiveEditorScene.removeFromArchive(ArchiveEditorScene.getSelected());
    }
}
