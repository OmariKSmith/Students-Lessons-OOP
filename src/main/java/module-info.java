module org.javaclass {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.javaclass to javafx.fxml;
    exports com.javaclass.exercises;
}