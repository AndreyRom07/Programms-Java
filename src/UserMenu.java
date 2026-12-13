import java.util.Scanner;

public class UserMenu {
    private final Scanner scanner;
    private final BookManagementMenu bookManagementMenu;

    public UserMenu(Scanner scanner, BookManagementMenu bookManagementMenu) {
        this.scanner = scanner;
        this.bookManagementMenu = bookManagementMenu;
    }

    public void showUserMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("======= МЕНЮ ПОЛЬЗОВАТЕЛЯ =======");
            System.out.println("\n1. Список книг");
            System.out.println("2. Поиск книг");
            System.out.println("3. Сортировка книг");
            System.out.println("0. Выход из учетной записи");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    bookManagementMenu.displayBookMenu();
                    break;
                case 2:
                    bookManagementMenu.searchBookMenu();
                    break;
                case 3:
                    bookManagementMenu.sortBookMenu();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\nОшибка: некорректный ввод.");
                    ConsoleUtil.pause(scanner);
            }
        } while (choice != 0);
    }
}
