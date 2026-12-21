
package figures;

import geometry2d.Figure;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class FiguresController {

    @FXML
    private Pane canvas;

    @FXML
    private Button deleteButton;

    private final Random random = new Random();

    // Связывает графическую фигуру с её объектом геометрической модели
    private final Map<Shape, Figure> modelByShape = new HashMap<>();

    private Shape selectedShape;

    private double dragOffsetX;
    private double dragOffsetY;

    @FXML
    public void initialize() {
        deleteButton.setDisable(true);
    }

    // Создание круга
    @FXML
    public void addCircle() {
        double radius = random.nextInt(30) + 25;

        geometry2d.Circle model = new geometry2d.Circle(radius);

        javafx.scene.shape.Circle circle =
                new javafx.scene.shape.Circle(0, 0, radius);

        addFigure(circle, model);
    }

    // Создание прямоугольника
    @FXML
    public void addRectangle() {
        double width = random.nextInt(70) + 60;
        double height = random.nextInt(50) + 40;

        geometry2d.Rectangle model =
                new geometry2d.Rectangle(width, height);

        javafx.scene.shape.Rectangle rectangle =
                new javafx.scene.shape.Rectangle(
                        -width / 2,
                        -height / 2,
                        width,
                        height
                );

        addFigure(rectangle, model);
    }

    // Создание треугольника
    @FXML
    public void addTriangle() {
        double base = random.nextInt(60) + 60;
        double height = random.nextInt(50) + 50;

        geometry2d.Triangle model =
                new geometry2d.Triangle(base, height);

        Polygon triangle = new Polygon(
                0, -height / 2,
                -base / 2, height / 2,
                base / 2, height / 2
        );

        addFigure(triangle, model);
    }

    // Создание эллипса
    @FXML
    public void addEllipse() {
        double radiusX = random.nextInt(40) + 35;
        double radiusY = random.nextInt(25) + 20;

        geometry2d.Ellipse model =
                new geometry2d.Ellipse(radiusX, radiusY);

        javafx.scene.shape.Ellipse ellipse =
                new javafx.scene.shape.Ellipse(
                        0, 0, radiusX, radiusY
                );

        addFigure(ellipse, model);
    }

    // Создание правильного шестиугольника
    @FXML
    public void addHexagon() {
        double side = random.nextInt(30) + 30;
        double radius = side;

        geometry2d.Hexagon model =
                new geometry2d.Hexagon(side);

        Polygon hexagon = new Polygon();

        for (int i = 0; i < 6; i++) {
            double angle = Math.toRadians(60 * i - 30);

            double x = radius * Math.cos(angle);
            double y = radius * Math.sin(angle);

            hexagon.getPoints().addAll(x, y);
        }

        addFigure(hexagon, model);
    }

    // Добавление фигуры на рабочую область
    private void addFigure(Shape shape, Figure model) {
        double x = random.nextDouble() *
                Math.max(1, canvas.getWidth() - 150) + 75;

        double y = random.nextDouble() *
                Math.max(1, canvas.getHeight() - 150) + 75;

        shape.setTranslateX(x);
        shape.setTranslateY(y);

        shape.setFill(randomColor());
        shape.setStroke(Color.DARKSLATEGRAY);
        shape.setStrokeWidth(1.5);

        modelByShape.put(shape, model);

        canvas.getChildren().add(shape);

        makeDraggable(shape);
    }

    // Случайный цвет
    private Color randomColor() {
        return Color.color(
                random.nextDouble(),
                random.nextDouble(),
                random.nextDouble(),
                0.8
        );
    }

    // Перетаскивание и выбор фигуры мышью
    private void makeDraggable(Shape shape) {

        shape.setOnMousePressed(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                selectShape(shape);

                dragOffsetX =
                        event.getSceneX() -
                                shape.getTranslateX();

                dragOffsetY =
                        event.getSceneY() -
                                shape.getTranslateY();

                shape.toFront();

                event.consume();
            }

            if (event.getButton() == MouseButton.SECONDARY) {
                shape.setFill(randomColor());
                event.consume();
            }
        });

        shape.setOnMouseDragged(event -> {
            if (event.isPrimaryButtonDown()
                    && selectedShape == shape) {

                javafx.geometry.Point2D point =
                        canvas.sceneToLocal(
                                event.getSceneX(),
                                event.getSceneY()
                        );

                shape.setTranslateX(point.getX() - dragOffsetX);
                shape.setTranslateY(point.getY() - dragOffsetY);

                event.consume();
            }
        });
    }

    // Выбор фигуры
    private void selectShape(Shape shape) {
        if (selectedShape != null) {
            selectedShape.setStroke(Color.DARKSLATEGRAY);
            selectedShape.setStrokeWidth(1.5);
        }

        selectedShape = shape;

        selectedShape.setStroke(Color.BLACK);
        selectedShape.setStrokeWidth(3);

        deleteButton.setDisable(false);
    }

    // Удаление выбранной фигуры
    @FXML
    public void deleteFigure() {
        if (selectedShape != null) {
            canvas.getChildren().remove(selectedShape);

            // Удаляем также объект геометрической модели
            modelByShape.remove(selectedShape);

            selectedShape = null;
            deleteButton.setDisable(true);
        }
    }
}
