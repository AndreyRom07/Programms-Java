import java.util.Scanner;

public class ConsoleUtil {

    public static int inputInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                return -1;
            }
        }
    }

    public static int inputChoice(Scanner scanner, String message, int min, int max) {
        while (true) {
            int value = inputInt(scanner, message);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("\nОшибка: некорректный ввод.\n");
        }
    }

    public static int inputPositiveInt(Scanner scanner, String message) {
        while (true) {
            int value = inputInt(scanner, message);
            if (value > 0) {
                return value;
            }
            System.out.println("\nОшибка: некорректный ввод.\n");
        }
    }

    public static String inputString(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }
            return input;
        }
    }

    public static int inputLibraryCardNumber(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (input.length() == 6) {
                try {
                    int number = Integer.parseInt(input);
                    if (number > 0) {
                        return number;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
            System.out.println("\nОшибка: некорректный ввод.\n");
        }
    }

    public static boolean inputBookLocation(Scanner scanner, String message) {
        int choice = inputChoice(scanner, message, 0, 1);
        if (choice == 1) {
            return true;
        } else {
            return false;
        }
    }

    public static void clearConsole() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    public static void pause(Scanner scanner) {
        System.out.print("\nНажмите клавишу Enter для продолжения...");;
        scanner.nextLine();
    }
}