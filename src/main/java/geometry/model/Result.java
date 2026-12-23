package geometry.model;

public record Result(FigureType type, String description, double value)
        implements Comparable<Result> {

    @Override
    public int compareTo(Result other) {
        return Double.compare(this.value, other.value);
    }

    @Override
    public String toString() {
        String operation = switch (type) {
            case RIGHT_TRIANGLE -> "Гипотенуза";
            case RECTANGLE -> "Диагональ";
        };
        return description + "\n" + operation + ": " + value;
    }
}
