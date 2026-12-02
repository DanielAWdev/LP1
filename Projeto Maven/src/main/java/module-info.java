module org.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    requires javafx.base;
    uses java.sql.Driver;

    opens org.example to javafx.fxml;
    opens org.example.controller to javafx.fxml;
    opens org.example.entity to javafx.base;
    exports org.example;
    exports org.example.controller;
    exports org.example.dao;
    exports org.example.entity;
}
