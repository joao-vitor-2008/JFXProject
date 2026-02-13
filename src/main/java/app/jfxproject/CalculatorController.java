package app.jfxproject;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculatorController {
    @FXML
    TextField textField;
    @FXML
    HBox resBox;

    Pattern validateInput = Pattern.compile("([\\-+]?\\d+(.\\d+)?)([\\-/+*{0-2}^]\\d+(\\.\\d+)?)+");
    Pattern findOperator = Pattern.compile("[\\-/*+^%]");
    Pattern findNumbers = Pattern.compile("\\d+(\\.\\d+)?");

    Pattern findParentheses = Pattern.compile("\\(([\\-+]?\\d+(.\\d+)?)([\\-/+*{0-2}^]\\d+(\\.\\d+)?)+\\)");
    Pattern findSquareBrackets = Pattern.compile("\\[\\]");
    Pattern findBraces = Pattern.compile("");

    @FXML
    protected void calculate() {
        // remove spaces and replace , by . and ** by ^. this prevents errors due to unknow signals
        String sentence = textField.getText().trim().replace(",", ".").replace("**", "^");
//        String sentence = ("10*2");

        if (validateInput.matcher(sentence).matches()) {
            Matcher opsMatcher = findOperator.matcher(sentence);
            Matcher numbersMatcher = findNumbers.matcher(sentence);
            ArrayList<String> numbersArray = new ArrayList<>();
            ArrayList<String> opsArray = new ArrayList<>();

            while (opsMatcher.find()) {
                opsArray.add(opsMatcher.group());
            }
            while (numbersMatcher.find()) {
                numbersArray.add(numbersMatcher.group());
            }

            while (!opsArray.isEmpty()) {
                int timesIndex = opsArray.indexOf("*");
                int slashIndex = opsArray.indexOf("/");
                int minusIndex = opsArray.indexOf("-");
                int plusIndex = opsArray.indexOf("+");
                int powerIndex = opsArray.indexOf("^");

                if (powerIndex != -1) {
                    double result = Math.pow(Double.parseDouble(numbersArray.get(powerIndex)), Double.parseDouble(numbersArray.get(powerIndex + 1)));
                    opsArray.remove(powerIndex);
                    numbersArray.remove(powerIndex);
                    numbersArray.remove(powerIndex);
                    numbersArray.add(powerIndex, String.valueOf(result));
                }
                if (timesIndex != -1) {
                    double result = Double.parseDouble(numbersArray.get(timesIndex)) * Double.parseDouble(numbersArray.get(timesIndex + 1));
                    opsArray.remove(timesIndex);
                    numbersArray.remove(timesIndex);
                    numbersArray.remove(timesIndex);
                    numbersArray.add(timesIndex, String.valueOf(result));
                }
                if (slashIndex != -1) {
                    double result = Double.parseDouble(numbersArray.get(slashIndex)) / Double.parseDouble(numbersArray.get(slashIndex + 1));
                    opsArray.remove(slashIndex);
                    numbersArray.remove(slashIndex);
                    numbersArray.remove(slashIndex);
                    numbersArray.add(slashIndex, String.valueOf(result));
                }
                if (minusIndex != -1) {
                    double result = Double.parseDouble(numbersArray.get(minusIndex)) - Double.parseDouble(numbersArray.get(minusIndex + 1));
                    opsArray.remove(minusIndex);
                    numbersArray.remove(minusIndex);
                    numbersArray.remove(minusIndex);
                    numbersArray.add(minusIndex, String.valueOf(result));
                }
                if (plusIndex != -1) {
                    double result = Double.parseDouble(numbersArray.get(plusIndex)) + Double.parseDouble(numbersArray.get(plusIndex + 1));
                    opsArray.remove(plusIndex);
                    numbersArray.remove(plusIndex);
                    numbersArray.remove(plusIndex);
                    numbersArray.add(plusIndex, String.valueOf(result));
                }
            }
            resBox.getChildren().clear();
            resBox.getChildren().add(new Label(numbersArray.getFirst()));

            textField.clear();
            textField.setText(numbersArray.getFirst());
        } else {
            resBox.getChildren().clear();
            resBox.getChildren().add(new Label("try type something like 12+5"));
        }
    }
}