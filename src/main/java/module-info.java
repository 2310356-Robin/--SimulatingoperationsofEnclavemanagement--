module com.example.simulatingoperationsofenclavemanagement {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.simulatingoperationsofenclavemanagement to javafx.fxml;
    exports com.example.simulatingoperationsofenclavemanagement;
}