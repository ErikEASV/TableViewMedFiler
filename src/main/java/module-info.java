module com.example.tableview33 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.tableview33 to javafx.fxml;
    exports com.example.tableview33;
}