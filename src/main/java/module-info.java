module com.example.simulatingoperationsofenclavemanagement {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.simulatingoperationsofenclavemanagement to javafx.fxml;
    opens com.example.simulatingoperationsofenclavemanagement.administrative to javafx.fxml;
    opens com.example.simulatingoperationsofenclavemanagement.PartnerUsers to javafx.fxml;
    exports com.example.simulatingoperationsofenclavemanagement;
}