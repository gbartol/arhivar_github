package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.CheckBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;

public class CompressHandler implements EventHandler<ActionEvent> {

    private final Stage stage;
    private final CheckBox isRecursive;

    public CompressHandler(Stage stage, CheckBox isRecursive) {
        this.stage = stage;
        this.isRecursive = isRecursive;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
    //Save As Dialog
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Archive As");
        //Filer for .zip extension
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("ZIP files (*.zip)", "*.zip")
        );
        //Default name
        fileChooser.setInitialFileName("NewArchive.zip");
        //Show dialog
        File selectedFile = fileChooser.showSaveDialog(stage);
        //Check if user selected a file
        if(selectedFile == null)
            return;
    //Recursive check
        if(isRecursive.isSelected())
            System.out.print("Compressing recursively...");
        else
            System.out.print("Compressing...");

        ArrayList<File> filesInArchive= ArchiveEditorScene.getFilesInArchive();

        System.out.println(selectedFile);
        System.out.println(filesInArchive);
    }
}
