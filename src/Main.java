import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        BookService bookService = new BookService();
        AuthenticationService authenticationService = new AuthenticationService(scanner, userService);
        BookManagementMenu bookManagementMenu = new BookManagementMenu(scanner, bookService);

        if (userService.getAllUsers().isEmpty()) {
            authenticationService.createDefaultAdmin();
        }

        while (authenticationService.showLoginScreen()) {
            User currentUser = authenticationService.getCurrentUser();
            if (currentUser.getRole() == User.ROLE_ADMIN) {
                UserManagementMenu userManagementMenu = new UserManagementMenu(scanner, userService, currentUser);
                AdminMenu adminMenu = new AdminMenu(scanner, bookManagementMenu, userManagementMenu);
                adminMenu.showAdminMenu();
            } else {
                UserMenu userMenu = new UserMenu(scanner, bookManagementMenu);
                userMenu.showUserMenu();
            }
            authenticationService.resetCurrentUser();
        }
        System.out.println("\nПрограмма завершена.");
        scanner.close();
    }
}
