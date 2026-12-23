package geometry.model;

import geometry.exception.InvalidDimensionException;

public class Rectangle extends Figure {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super(FigureType.RECTANGLE);

        if (!checkData(width) || !checkData(height)) {
            throw new InvalidDimensionException("Стороны должны быть положительными конечными числами");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculate() {
        return Math.hypot(width, height);
    }

    @Override
    public String toString() {
        return super.toString() + ": ширина = " + width
                + ", высота = " + height;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        Rectangle rectangle = (Rectangle) obj;

        return width == rectangle.width
                && height == rectangle.height;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Double.hashCode(width);
        result = 31 * result + Double.hashCode(height);

        return result;
    }
}