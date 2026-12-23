package geometry.model;

public abstract class Figure implements Comparable<Figure> {
    private final FigureType type;

    public Figure(FigureType type) {
        this.type = type;
    }

    public String getName() {
        return type.getName();
    }

    public abstract double calculate();

    public Result getResult() {
        return new Result(type, toString(), calculate());
    }

    public static boolean checkData(double value) {
        return value > 0 && value <= Double.MAX_VALUE;
    }

    @Override
    public int compareTo(Figure other) {
        return Double.compare(this.calculate(), other.calculate());
    }

    @Override
    public String toString() {
        return type.getName();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Figure figure = (Figure) obj;

        return type == figure.type;
    }

    @Override
    public int hashCode() {
        return getName().hashCode();
    }
}
