import java.util.List;
import java.util.Scanner;

public class UserManagementMenu {
    private final Scanner scanner;
    private final UserService userService;
    private final User currentUser;

    public UserManagementMenu(Scanner scanner, UserService userService, User currentUser) {
        this.scanner = scanner;
        this.userService = userService;
        this.currentUser = currentUser;
    }

    public void showUserManagementMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("======= МЕНЮ УПРАВЛЕНИЯ ПОЛЬЗОВАТЕЛЯМИ =======\n");
            System.out.println("1. Добавление пользователей");
            System.out.println("2. Редактирование пользователей");
            System.out.println("3. Удаление пользователей");
            System.out.println("4. Список пользователей");
            System.out.println("0. Возврат в меню");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    editUserMenu();
                    break;
                case 3:
                    deleteUser();
                    break;
                case 4:
                    displayUser();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\nОшибка: некорректный ввод.");
                    ConsoleUtil.pause(scanner);
            }
        } while (choice != 0);
    }

    private void addUser() {
        ConsoleUtil.clearConsole();
        System.out.println("======= МЕНЮ ДОБАВЛЕНИЯ ПОЛЬЗОВАТЕЛЕЙ =======");
        String login;
        while (true) {
            login = ConsoleUtil.inputString(scanner, "\nВведите логин: ");
            if (!userService.isLoginUnique(login)) {
                System.out.println("\nОшибка: данный логин уже существует.");
            } else {
                break;
            }
        }
        String password = ConsoleUtil.inputString(scanner, "Введите пароль: ");
        int role = ConsoleUtil.inputChoice(scanner, "Введите роль (1 - пользователь, 2 - администратор): ", 1, 2);

        userService.addUser(new User(login, password, role));
        System.out.println("\nУчетная запись успешно добавлена.");
        ConsoleUtil.pause(scanner);
    }

    private void editUserMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("======= МЕНЮ РЕДАКТИРОВАНИЯ ПОЛЬЗОВАТЕЛЕЙ =======\n");
            System.out.println("1. Редактирование собственной учетной записи");
            System.out.println("2. Редактирование пользовательских учетных записей");
            System.out.println("0. Возврат в меню");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    editOwnUser();
                    break;
                case 2:
                    editOtherUser();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\nОшибка: некорректный ввод.");
                    ConsoleUtil.pause(scanner);
            }
        } while (choice != 0);
    }

    private void editOwnUser() {
        ConsoleUtil.clearConsole();
        System.out.println("======= РЕДАКТИРОВАНИЕ СОБСТВЕННОЙ УЧЕТНОЙ ЗАПИСИ =======");
        String newLogin;
        while (true) {
            newLogin = ConsoleUtil.inputString(scanner, "\nВведите новый логин: ");
            if (!newLogin.equals(currentUser.getLogin()) && !userService.isLoginUnique(newLogin)) {
                System.out.println("\nОшибка: данный логин уже существует.");
            } else {
                break;
            }
        }
        currentUser.setLogin(newLogin);
        currentUser.setPassword(ConsoleUtil.inputString(scanner, "Введите новый пароль: "));
        userService.saveUser();
        System.out.println("\nУчетная запись успешно отредактирована.");
        ConsoleUtil.pause(scanner);
    }

    private void editOtherUser() {
        ConsoleUtil.clearConsole();
        System.out.println("======= РЕДАКТИРОВАНИЕ ПОЛЬЗОВАТЕЛЬСКИХ УЧЕТНЫХ ЗАПИСЕЙ =======\n");
        List<User> users = userService.getUserRole(User.ROLE_USER);
        if (users.isEmpty()) {
            System.out.println("\nСписок пуст.");
            ConsoleUtil.pause(scanner);
            return;
        }
        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i).getLogin() + " (Пользователь)");
        }

        System.out.println();
        int choice = ConsoleUtil.inputChoice(scanner, "Выберите учетную запись (0 - возврат в меню): ", 0, users.size());
        if (choice == 0) {
            return;
        }

        User selectedUser = users.get(choice - 1);
        String newLogin;
        while (true) {
            newLogin = ConsoleUtil.inputString(scanner, "\nВведите новый логин: ");
            if (!newLogin.equals(selectedUser.getLogin()) && !userService.isLoginUnique(newLogin)) {
                System.out.println("\nОшибка: данный логин уже существует.");
            } else {
                break;
            }
        }

        selectedUser.setLogin(newLogin);
        selectedUser.setPassword(ConsoleUtil.inputString(scanner, "Введите новый пароль: "));
        selectedUser.setRole(ConsoleUtil.inputChoice(scanner, "Введите новую роль (1 - пользователь, 2 - администратор): ", 1, 2));

        userService.saveUser();
        System.out.println("\nУчетная запись успешно отредактирована.");
        ConsoleUtil.pause(scanner);
    }

    private void deleteUser() {
        ConsoleUtil.clearConsole();
        System.out.println("\n======= МЕНЮ УДАЛЕНИЯ ПОЛЬЗОВАТЕЛЕЙ =======\n");
        List<User> allUsers = userService.getAllUsers();
        for (int i = 0; i < allUsers.size(); i++) {
            String roleName = (allUsers.get(i).getRole() == User.ROLE_ADMIN) ? "Администратор" : "Пользователь";
            System.out.println((i + 1) + ". " + allUsers.get(i).getLogin() + " (" + roleName + ")");
        }

        User target;
        while (true) {
            int choice = ConsoleUtil.inputChoice(scanner, "\nВыберите учетную запись (0 - возврат в меню): ", 0, allUsers.size());
            if (choice == 0) {
                return;
            }
            target = allUsers.get(choice - 1);
            if (target == currentUser) {
                System.out.println("\nОшибка: невозможно удалить собственную учетную запись.");
            } else if (target.getRole() == User.ROLE_ADMIN) {
                System.out.println("\nОшибка: невозможно удалить учетную запись администратора.");
            } else {
                break;
            }
        }

        System.out.print("\nВы действительно желаете удалить данную учетную запись? (Y - подтверждение): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            userService.deleteUser(target);
            System.out.println("\nУчетная запись успешно удалена.");
        } else {
            System.out.println("\nУдаление учетной записи отменено.");
        }
        ConsoleUtil.pause(scanner);
    }

    private void displayUser() {
        ConsoleUtil.clearConsole();
        System.out.println("\n======= МЕНЮ СПИСКА ПОЛЬЗОВАТЕЛЕЙ =======\n");
        List<User> allUsers = userService.getAllUsers();
        for (int i = 0; i < allUsers.size(); i++) {
            String roleName = (allUsers.get(i).getRole() == User.ROLE_ADMIN) ? "Администратор" : "Пользователь";
            System.out.println((i + 1) + ". " + allUsers.get(i).getLogin() + " (" + roleName + ")");
        }
        ConsoleUtil.pause(scanner);
    }
}
