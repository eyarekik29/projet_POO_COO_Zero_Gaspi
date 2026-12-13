module com.example.zerogaspi {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.zerogaspi to javafx.fxml;
    exports com.example.zerogaspi;
}