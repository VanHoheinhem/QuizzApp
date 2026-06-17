module com.mycompany.quizzappv1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.quizzappv1 to javafx.fxml;
    exports com.mycompany.quizzappv1;
}
