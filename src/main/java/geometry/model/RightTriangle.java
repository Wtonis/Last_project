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

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        RightTriangle triangle = (RightTriangle) obj;

        return a == triangle.a && b == triangle.b;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Double.hashCode(a);
        result = 31 * result + Double.hashCode(b);

        return result;
    }
}