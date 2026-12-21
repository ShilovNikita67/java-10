
package calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.math.BigDecimal;

public class CalculatorController {

    @FXML
    private TextField display;

    private boolean internalChange = false;

    // Инициализация калькулятора
    @FXML
    private void initialize() {

        display.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    if (internalChange) {
                        return;
                    }

                    if (!isValidPartial(newValue)) {
                        internalChange = true;
                        display.setText(oldValue);
                        display.positionCaret(oldValue.length());
                        internalChange = false;
                    }
                }
        );

        // Обработка клавиатуры
        display.addEventFilter(KeyEvent.KEY_PRESSED, event -> {

            if (event.getCode() == KeyCode.ENTER) {
                calculate();
                event.consume();
            }

            if (event.getCode() == KeyCode.ESCAPE) {
                clear();
                event.consume();
            }
        });
    }

    // Обработка нажатий кнопок
    @FXML
    private void handleButton(javafx.event.ActionEvent event) {

        Button button = (Button) event.getSource();
        String value = button.getText();

        switch (value) {

            case "C":
                clear();
                break;

            case "⌫":
                deleteLast();
                break;

            case "±":
                toggleSign();
                break;

            case "=":
                calculate();
                break;

            default:
                appendSymbol(value);
                break;
        }
    }

    // Добавление символа
    private void appendSymbol(String symbol) {

        // Замена символов интерфейса
        if (symbol.equals("×")) {
            symbol = "*";
        }

        if (symbol.equals("÷")) {
            symbol = "/";
        }

        String current = display.getText();

        // Проверяем арифметические операторы
        boolean isOperator =
                symbol.equals("+")
                        || symbol.equals("-")
                        || symbol.equals("*")
                        || symbol.equals("/");

        if (isOperator) {

            // Если поле пустое, разрешаем только минус
            if (current.isEmpty()) {

                if (symbol.equals("-")) {
                    setDisplay("-");
                }

                return;
            }

            char last = current.charAt(current.length() - 1);

            // Проверяем, стоит ли оператор в конце
            if (isOperator(last)) {

                // Разрешаем отрицательное число после оператора
                if (symbol.equals("-")
                        && (last == '+' || last == '*'
                        || last == '/')) {

                    setDisplay(current + symbol);
                    return;
                }

                // Не допускаем два оператора подряд
                // Заменяем предыдущий оператор новым
                current = current.substring(0, current.length() - 1);
            }

            String candidate = current + symbol;

            if (isValidPartial(candidate)) {
                setDisplay(candidate);
            }

            return;
        }

        // Добавление цифр и десятичной точки
        String candidate = current + symbol;

        if (isValidPartial(candidate)) {
            setDisplay(candidate);
        }
    }

    // Проверка правильности вводимого выражения
    private boolean isValidPartial(String expression) {

        if (expression.isEmpty()) {
            return true;
        }

        boolean expectingNumber = true;
        boolean hasDigit = false;
        boolean hasDecimal = false;
        boolean signAllowed = true;

        for (int i = 0; i < expression.length(); i++) {

            char c = expression.charAt(i);

            if (Character.isDigit(c)) {

                hasDigit = true;
                expectingNumber = false;
                signAllowed = false;

            } else if (c == '.' || c == ',') {

                if (hasDecimal) {
                    return false;
                }

                hasDecimal = true;
                expectingNumber = false;
                signAllowed = false;

            } else if (c == '+' || c == '-') {

                if (expectingNumber && signAllowed && c == '-') {

                    // Унарный минус
                    signAllowed = false;

                } else if (!expectingNumber && hasDigit) {

                    // Обычная арифметическая операция
                    expectingNumber = true;
                    hasDigit = false;
                    hasDecimal = false;
                    signAllowed = true;

                } else {
                    return false;
                }

            } else if (c == '*' || c == '/') {

                if (expectingNumber || !hasDigit) {
                    return false;
                }

                expectingNumber = true;
                hasDigit = false;
                hasDecimal = false;
                signAllowed = true;

            } else {
                return false;
            }
        }

        return true;
    }

    // Изменение знака последнего числа
    private void toggleSign() {

        String expression = display.getText();

        if (expression.isEmpty()) {
            setDisplay("-");
            return;
        }

        int start = expression.length();

        // Находим начало последнего числа
        while (start > 0) {

            char c = expression.charAt(start - 1);

            if (Character.isDigit(c) || c == '.' || c == ',') {
                start--;
            } else {
                break;
            }
        }

        // Если перед числом уже есть унарный минус
        if (start > 0
                && expression.charAt(start - 1) == '-'
                && (start - 1 == 0
                || isOperator(expression.charAt(start - 2)))) {

            setDisplay(
                    expression.substring(0, start - 1)
                            + expression.substring(start)
            );

        } else {

            setDisplay(
                    expression.substring(0, start)
                            + "-"
                            + expression.substring(start)
            );
        }
    }

    // Проверка арифметического оператора
    private boolean isOperator(char c) {

        return c == '+'
                || c == '-'
                || c == '*'
                || c == '/';
    }

    // Удаление последнего символа
    private void deleteLast() {

        String expression = display.getText();

        if (!expression.isEmpty()) {

            setDisplay(
                    expression.substring(0, expression.length() - 1)
            );
        }
    }

    // Очистка поля
    private void clear() {
        setDisplay("");
    }

    // Изменение текста на экране
    private void setDisplay(String value) {

        internalChange = true;

        display.setText(value);
        display.positionCaret(value.length());

        internalChange = false;
    }

    // Вычисление выражения
    private void calculate() {

        String expression = display.getText();

        if (expression.isEmpty()) {
            return;
        }

        try {

            double result = evaluate(expression);

            if (!Double.isFinite(result)) {
                throw new ArithmeticException(
                        "Результат не является конечным числом."
                );
            }

            String formattedResult =
                    BigDecimal.valueOf(result)
                            .stripTrailingZeros()
                            .toPlainString();

            setDisplay(formattedResult);

        } catch (ArithmeticException e) {

            showError(e.getMessage());
            clear();

        } catch (RuntimeException e) {

            showError(
                    "Некорректное математическое выражение."
            );

            clear();
        }
    }

    // Передача выражения парсеру
    private double evaluate(String expression) {

        Parser parser = new Parser(expression);

        return parser.parse();
    }

    // Отображение ошибки
    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Ошибка вычисления");
        alert.setHeaderText("Невозможно выполнить операцию");
        alert.setContentText(message);

        alert.showAndWait();
    }

    // Парсер математических выражений
    private static class Parser {

        private final String expression;
        private int position = 0;

        Parser(String expression) {
            this.expression = expression;
        }

        // Последовательное выполнение операций
        private double parse() {

            double result = readNumber();

            while (position < expression.length()) {

                char operator = expression.charAt(position);
                position++;

                double number = readNumber();

                switch (operator) {

                    case '+':
                        result += number;
                        break;

                    case '-':
                        result -= number;
                        break;

                    case '*':
                        result *= number;
                        break;

                    case '/':

                        if (number == 0) {
                            throw new ArithmeticException(
                                    "Деление на ноль запрещено!"
                            );
                        }

                        result /= number;
                        break;

                    default:
                        throw new IllegalArgumentException(
                                "Неизвестная операция."
                        );
                }
            }

            return result;
        }

        // Чтение числа
        private double readNumber() {

            int start = position;

            // Проверяем знак числа
            if (position < expression.length()
                    && (expression.charAt(position) == '-'
                    || expression.charAt(position) == '+')) {

                position++;
            }

            boolean hasDigit = false;

            // Читаем целую часть
            while (position < expression.length()
                    && Character.isDigit(
                    expression.charAt(position))) {

                hasDigit = true;
                position++;
            }

            // Читаем дробную часть
            if (position < expression.length()
                    && (expression.charAt(position) == '.'
                    || expression.charAt(position) == ',')) {

                position++;

                while (position < expression.length()
                        && Character.isDigit(
                        expression.charAt(position))) {

                    hasDigit = true;
                    position++;
                }
            }

            if (!hasDigit) {
                throw new IllegalArgumentException(
                        "Некорректное число."
                );
            }

            String number = expression.substring(start, position)
                    .replace(',', '.');

            return Double.parseDouble(number);
        }
    }
}
