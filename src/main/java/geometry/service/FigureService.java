package geometry.service;

import geometry.model.Figure;
import geometry.model.FigureType;
import geometry.model.Rectangle;
import geometry.model.Result;
import geometry.model.RightTriangle;
import geometry.exception.CalculationException;

public class FigureService {
    public Result calculate(String type, String first, String second)
            throws CalculationException {
        FigureType figureType = FigureType.valueOf(type);
        double a = Double.parseDouble(first);
        double b = Double.parseDouble(second);

        Figure figure = switch (figureType) {
            case RIGHT_TRIANGLE -> new RightTriangle(a, b);
            case RECTANGLE -> new Rectangle(a, b);
        };

        Result result = figure.getResult();
        if (!Double.isFinite(result.value())) {
            throw new CalculationException("Результат слишком велик для типа double");
        }
        return result;
    }
}
