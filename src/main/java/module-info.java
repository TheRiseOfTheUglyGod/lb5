module ru.kafpin.lb5 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens ru.kafpin.lb5 to javafx.fxml;
    exports ru.kafpin.lb5;
}