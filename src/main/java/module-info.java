module com.musicapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.musicapp to javafx.fxml;
    opens com.musicapp.controller to javafx.fxml;
    opens com.musicapp.model to javafx.base;
    
    exports com.musicapp;
    exports com.musicapp.controller;
    exports com.musicapp.model;
}
