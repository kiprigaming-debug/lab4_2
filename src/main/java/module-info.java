module org.example.lab4_1fx.lab4_2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.lab4_1fx.lab4_2 to javafx.fxml;
    exports org.example.lab4_1fx.lab4_2;
}
