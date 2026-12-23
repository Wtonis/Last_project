package geometry.model;

public enum FigureType {
    RIGHT_TRIANGLE("Прямоугольный треугольник"),
    RECTANGLE("Прямоугольник");

    private final String name;

    FigureType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
