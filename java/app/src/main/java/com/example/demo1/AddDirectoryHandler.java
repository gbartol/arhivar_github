package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

import java.io.File;

public class AddDirectoryHandler implements EventHandler<ActionEvent> {

    private final Stage stage;

    public AddDirectoryHandler(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        File file = directoryChooser.showDialog(stage);

        if(file != null)
            ArchiveEditorScene.addFileInArchive(file);
    }
}
