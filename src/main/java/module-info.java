module app.jfxproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens app.jfxproject to javafx.fxml;
    exports app.jfxproject;
}