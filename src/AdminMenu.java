import java.util.Scanner;

public class AdminMenu {
    private final Scanner scanner;
    private final BookManagementMenu bookManagementMenu;
    private final UserManagementMenu userManagementMenu;

    public AdminMenu(Scanner scanner, BookManagementMenu bookManagementMenu, UserManagementMenu userManagementMenu) {
        this.scanner = scanner;
        this.bookManagementMenu = bookManagementMenu;
        this.userManagementMenu = userManagementMenu;
    }

    public void showAdminMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("\n======= МЕНЮ АДМИНИСТРАТОРА =======");
            System.out.println("\n1. Управление книгами");
            System.out.println("2. Управление пользователями");
            System.out.println("0. Выход из учетной записи");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    bookManagementMenu.showBookManagementMenu();
                    break;
                case 2:
                    userManagementMenu.showUserManagementMenu();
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
