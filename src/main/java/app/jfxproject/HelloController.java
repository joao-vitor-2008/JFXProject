package app.jfxproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HelloController {
    @FXML
    Label welcomeText;
    @FXML
    TextField nameField;

    @FXML
    private VBox labelsBox;

    @FXML
    protected void separateNames(ActionEvent event) {
        String name = nameField.getText();

        String[] parts = name.split("\\s+");

        for (int i = 0; i < parts.length; i++) {
            Label label = new Label("Your "+ (i + 1) +"º name is: "+ parts[i]);
            labelsBox.getChildren().add(label);
        }
    }
}