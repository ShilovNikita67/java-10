
package geometry2d;

public class Triangle implements Figure {

    private final double base;
    private final double height;

    public Triangle(double base, double height) {

        if (base <= 0 || height <= 0
                || !Double.isFinite(base)
                || !Double.isFinite(height)) {
            throw new IllegalArgumentException(
                    "Размеры треугольника должны быть положительными"
            );
        }

        this.base = base;
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double getArea() {
        return base * height / 2;
    }

    @Override
    public double getPerimeter() {
        double side = Math.sqrt(
                Math.pow(base / 2, 2) + Math.pow(height, 2)
        );

        return base + 2 * side;
    }

    @Override
    public String toString() {
        return "Triangle: base=" + base + ", height=" + height;
    }
}
