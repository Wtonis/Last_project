package geometry.model;

import geometry.exception.InvalidDimensionException;

public class RightTriangle extends Figure {
    private double a;
    private double b;

    public RightTriangle(double a, double b) {
        super(FigureType.RIGHT_TRIANGLE);

        if (!checkData(a) || !checkData(b)) {
            throw new InvalidDimensionException("Катеты должны быть положительными конечными числами");
        }
        this.a = a;
        this.b = b;
    }

    @Override
    public double calculate() {
        return Math.hypot(a, b);
    }

    @Override
    public String toString() {
        return super.toString() + ": катет a = " + a
                + ", катет b = " + b;
    }

}
