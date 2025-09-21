module org.example.javafxprac {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.javafxprac to javafx.fxml;
    exports org.example.javafxprac;
}