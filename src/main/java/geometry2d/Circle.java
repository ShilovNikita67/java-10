
package geometry2d;

public class Circle implements Figure {

    private final double radius;

    public Circle(double radius) {

        if (radius <= 0 || !Double.isFinite(radius)) {
            throw new IllegalArgumentException(
                    "Радиус должен быть положительным числом"
            );
        }

        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle radius=" + radius;
    }
}
