module com.example.noticiasjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires org.xerial.sqlitejdbc;

    opens com.example.noticiasjavafx to javafx.fxml;
    exports com.example.noticiasjavafx;
}