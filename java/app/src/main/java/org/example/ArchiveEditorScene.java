package org.example;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;


public class ArchiveEditorScene {

    private static ArrayList<File> filesInArchive = new ArrayList<>();
    private static ListView<String> fileList = new ListView<>();

    public static Scene create(Stage stage, String archiveName) {

    //Top menu
        TopMenu izbornik = new TopMenu();
        izbornik.getOpen().setOnAction(new OpenArchiveHandler(stage));

    //Checkbox
        CheckBox isRecursive = new CheckBox("Recursive");

    //Buttons
        //Add File
        Button addFile = new Button("Add File");
        addFile.setMaxSize(200,400);
        addFile.setOnAction(new AddFileHandler(stage));
        //Add Directory
        Button addDirectory = new Button("Add Directory");
        addDirectory.setMaxSize(200,400);
        addDirectory.setOnAction(new AddDirectoryHandler(stage));
        //Remove File
        Button remove = new Button("Remove");
        remove.setMaxSize(200,400);
        remove.setOnAction(new RemoveHandler(stage));
        //Compress
        Button compress = new Button("Compress");
        compress.setMaxSize(200,400);
        compress.setOnAction(new CompressHandler(stage, isRecursive));


        HBox hBox = new HBox(addFile, addDirectory, remove);
        BorderPane topBorderPane = new BorderPane();
        topBorderPane.setLeft(hBox);
        topBorderPane.setRight(isRecursive);
        BorderPane.setAlignment(isRecursive, Pos.CENTER_RIGHT);


        BorderPane bottomBorderPane = new BorderPane(compress);
        BorderPane.setAlignment(compress, Pos.BOTTOM_RIGHT);

        VBox vBox = new VBox(izbornik, topBorderPane, fileList, bottomBorderPane);

        Scene scene = new Scene(vBox, 500, 300);

        //Apply CSS
        File f = new File("src/main/resources/org/example/primer-dark.css");
        scene.getStylesheets().add("file:///" + f.getAbsolutePath().replace("\\", "/"));

    //Stage
        //Properties
        stage.setTitle(archiveName);
        stage.setScene(scene);
        stage.show();
        return scene;
    }

    public static void addFileInArchive(File file) {
        filesInArchive.add(file);
        fileList.getItems().add(file.getName());
    }

    public static void removeFromArchive(String selected) {
        if(selected != null) {
            fileList.getItems().remove(selected);
            filesInArchive.removeIf(f -> f.getName().equals(selected));
        }
    }

    public static String getSelected() {
        return fileList.getSelectionModel().getSelectedItem();
    }

    public static ArrayList<File> getFilesInArchive() {
        return filesInArchive;
    }
}
