package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

public class AddFileHandler implements EventHandler<ActionEvent> {

    private final Stage stage;

    public AddFileHandler(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        List<File> files = fileChooser.showOpenMultipleDialog(stage);

        if(files != null)
            for(File file : files)
                ArchiveEditorScene.addFileInArchive(file);
    }
}
