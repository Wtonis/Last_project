package geometry.app;

import geometry.exception.CalculationException;
import geometry.exception.InvalidDimensionException;
import geometry.model.FigureType;
import geometry.model.Result;
import geometry.service.FigureService;
import geometry.service.HistoryManager;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final FigureService service = new FigureService();
    private final HistoryManager history = new HistoryManager();

    public void run() {
        try {
            history.load();
        } catch (IOException e) {
            System.out.println("Ошибка чтения истории: " + e.getMessage());
            return;
        }

        System.out.println("Загружено результатов: " + history.size());

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                if (!scanner.hasNextLine()) {
                    break;
                }
                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {
                        case "1" -> calculate(scanner, FigureType.RIGHT_TRIANGLE);
                        case "2" -> calculate(scanner, FigureType.RECTANGLE);
                        case "3" -> showHistory();
                        case "0" -> { return; }
                        default -> System.out.println("Неизвестное действие");
                    }
                } catch (IOException e) {
                    System.out.println("Ошибка записи истории: " + e.getMessage());
                    break;
                }
            }
        }
    }

    private void printMenu() {
        System.out.println("\n1. Рассчитать гипотенузу");
        System.out.println("2. Рассчитать диагональ");
        System.out.println("3. Показать историю");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private void calculate(Scanner scanner, FigureType type) throws IOException {
        System.out.print("Введите первый размер: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String first = scanner.nextLine();
        System.out.print("Введите второй размер: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String second = scanner.nextLine();

        try {
            Result result = service.calculate(type.name(), first, second);
            history.add(result);
            System.out.println(result);
            System.out.println("Результат сохранён");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: размеры должны быть числами");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (InvalidDimensionException | CalculationException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showHistory() {
        List<Result> results = history.getSortedResults();
        if (results.isEmpty()) {
            System.out.println("История пуста");
        }
        for (Result result : results) {
            System.out.println(result);
        }
    }
}
