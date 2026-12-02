module org.vv.tarea8ddi {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.vv.tarea8ddi to javafx.fxml;
    exports com.vv.tarea8ddi;
}