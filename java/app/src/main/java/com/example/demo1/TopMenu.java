package com.example.demo1;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

public class TopMenu extends MenuBar {

    private MenuItem open;

    public TopMenu() {
        //File
        Menu file = new Menu("Files");
        open = new MenuItem("Open");
        file.getItems().add(open);
        //Edit
        Menu edit = new Menu("Edit");
        //View
        Menu view = new Menu("View");
        MenuItem zoomIn = new MenuItem("Zoom in");
        MenuItem zoomOut = new MenuItem("Zoom out");
        view.getItems().add(zoomIn);
        view.getItems().add(zoomOut);

        this.getMenus().addAll(file, edit, view);
    }

    public MenuItem getOpen() {
        return open;
    }
}
