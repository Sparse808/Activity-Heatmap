module com.mycompany.activityheatmap {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.activityheatmap to javafx.fxml;
    exports com.mycompany.activityheatmap;
}
