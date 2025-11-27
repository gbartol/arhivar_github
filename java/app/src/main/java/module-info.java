module org.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jdk.jfr;
    requires java.logging;
    requires javafx.graphics;


    opens org.example to javafx.fxml;
    exports org.example;
}