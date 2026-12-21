
package geometry2d;

public class Hexagon implements Figure {

    private final double side;

    public Hexagon(double side) {

        if (side <= 0 || !Double.isFinite(side)) {
            throw new IllegalArgumentException(
                    "Сторона шестиугольника должна быть положительной"
            );
        }

        this.side = side;
    }

    public double getSide() {
        return side;
    }

    @Override
    public double getArea() {
        return (3 * Math.sqrt(3) / 2) * side * side;
    }

    @Override
    public double getPerimeter() {
        return 6 * side;
    }

    @Override
    public String toString() {
        return "Hexagon: side=" + side;
    }
}
