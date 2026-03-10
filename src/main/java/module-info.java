module org.example.bankingappsolid {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;


    opens Controllers to javafx.fxml;
    opens org.example.bankingappsolid to javafx.fxml;
    opens Model to javafx.base, javafx.fxml;

    exports BankingApp;
    exports Model;
}