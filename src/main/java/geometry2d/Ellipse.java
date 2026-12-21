
package geometry2d;

public class Ellipse implements Figure {

    private final double radiusX;
    private final double radiusY;

    public Ellipse(double radiusX, double radiusY) {

        if (radiusX <= 0 || radiusY <= 0
                || !Double.isFinite(radiusX)
                || !Double.isFinite(radiusY)) {
            throw new IllegalArgumentException(
                    "Полуоси эллипса должны быть положительными"
            );
        }

        this.radiusX = radiusX;
        this.radiusY = radiusY;
    }

    public double getRadiusX() {
        return radiusX;
    }

    public double getRadiusY() {
        return radiusY;
    }

    @Override
    public double getArea() {
        return Math.PI * radiusX * radiusY;
    }

    @Override
    public double getPerimeter() {

        double a = radiusX;
        double b = radiusY;

        // Приближение Рамануджана
        double h = Math.pow(a - b, 2)
                / Math.pow(a + b, 2);

        return Math.PI * (a + b)
                * (1 + (3 * h) / (10 + Math.sqrt(4 - 3 * h)));
    }

    @Override
    public String toString() {
        return "Ellipse: radiusX=" + radiusX
                + ", radiusY=" + radiusY;
    }
}
