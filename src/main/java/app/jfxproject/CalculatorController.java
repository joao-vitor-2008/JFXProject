package app.jfxproject;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

import java.util.regex.Pattern;

public class CalculatorController {
    @FXML
    TextField textField;

    @FXML
    HBox resBox;

    Pattern validate = Pattern.compile("(\\d+(.\\d+)?)([\\-/+*]\\d+(.\\d+)?)+");
    Pattern findPlus = Pattern.compile("\\+");
    Pattern findMinus = Pattern.compile("-");
    Pattern findSlash = Pattern.compile("/");
    Pattern findTimes = Pattern.compile("\\*");

    double result;

    @FXML
    protected void calculate() {
        String sentence = textField.getText().replace(",", ".");
        if (validate.matcher(sentence).matches()) {
            resBox.getChildren().clear();
            String[] parts = sentence.split("[\\-+/*]");
            double number1 = Double.parseDouble(parts[0]);
            double number2 = Double.parseDouble(parts[1]);

            if (findMinus.matcher(sentence).find()) {
                result = number1 - number2;
            }
            if (findPlus.matcher(sentence).find()) {
                result = number1 + number2;
            }
            if (findSlash.matcher(sentence).find()) {
                if (number2 == 0) {
                    resBox.getChildren().clear();
                    resBox.getChildren().add(new Label("Impossible to divide by zero"));
                } else {
                    result = number1 / number2;
                }
            }
            if (findTimes.matcher(sentence).find()) {
                result = number1 * number2;
            }

            resBox.getChildren().add(new Label(String.valueOf(result)));
        } else {
            resBox.getChildren().clear();
            resBox.getChildren().add(new Label("try type something like 12+5"));
        }
    }
}