module gui{
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens gui to javafx.fxml;
    opens main to javafx.fxml;
    opens domain to javafx.base;

    exports gui;
    exports main;
}