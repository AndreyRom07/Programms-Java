import java.util.Scanner;

public class AuthenticationService {
    private static final int MAX_ATTEMPTS = 3;
    private final Scanner scanner;
    private final UserService userService;
    private User currentUser;

    public AuthenticationService(Scanner scanner, UserService userService) {
        this.scanner = scanner;
        this.userService = userService;
    }

    public void createDefaultAdmin() {
        User admin = new User("admin", "admin", User.ROLE_ADMIN);
        userService.addUser(admin);
        System.out.println("Создана учетная запись администратора по умолчанию.");
        System.out.println("\nЛогин: admin");
        System.out.println("Пароль: admin");
        ConsoleUtil.pause(scanner);
    }

    public boolean showLoginScreen() {
        int attempts = 0;
        while (attempts < MAX_ATTEMPTS) {
            ConsoleUtil.clearConsole();
            System.out.println("======= ПРОГРАММА УЧЕТА КНИГ В БИБЛИОТЕКЕ =======\n");
            System.out.println("Авторизация:");
            System.out.print("\nВведите символ для начала авторизации (0 - завершение программы): ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("0")) {
                currentUser = null;
                return false;
            }

            String login = ConsoleUtil.inputString(scanner, "\nВведите логин: ");
            String password = ConsoleUtil.inputString(scanner, "Введите пароль: ");

            User authentication = userService.authentication(login, password);
            if (authentication != null) {
                currentUser = authentication;
                System.out.println("\nАвторизация успешно выполнена.");
                ConsoleUtil.pause(scanner);
                return true;
            }

            attempts++;
            System.out.println("\nОшибка: неверный логин или пароль.");
            if (attempts >= MAX_ATTEMPTS) {
                System.out.println("\nПревышено максимальное количество попыток.");
                currentUser = null;
                return false;
            }
            System.out.println("\nОсталось попыток авторизации: " + (MAX_ATTEMPTS - attempts));
            ConsoleUtil.pause(scanner);
        }
        return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void resetCurrentUser() {
        currentUser = null;
    }
}