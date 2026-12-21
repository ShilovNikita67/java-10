
package geometry2d;

public class Rectangle implements Figure {

    private final double sideA;
    private final double sideB;

    public Rectangle(double sideA, double sideB) {

        if (sideA <= 0 || !Double.isFinite(sideA)) {
            throw new IllegalArgumentException(
                    "Первая сторона должна быть положительной"
            );
        }

        if (sideB <= 0 || !Double.isFinite(sideB)) {
            throw new IllegalArgumentException(
                    "Вторая сторона должна быть положительной"
            );
        }

        this.sideA = sideA;
        this.sideB = sideB;
    }

    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    @Override
    public double getArea() {
        return sideA * sideB;
    }

    @Override
    public double getPerimeter() {
        return 2 * (sideA + sideB);
    }

    @Override
    public String toString() {
        return "Rectangle sideA=" + sideA
                + " sideB=" + sideB;
    }
}
