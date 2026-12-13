import java.util.List;
import java.util.Scanner;
import java.util.Comparator;

public class BookManagementMenu {
    private final Scanner scanner;
    private final BookService bookService;

    public BookManagementMenu(Scanner scanner, BookService bookService) {
        this.scanner = scanner;
        this.bookService = bookService;
    }

    public void showBookManagementMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("======= МЕНЮ УПРАВЛЕНИЯ КНИГАМИ =======\n");
            System.out.println("1. Добавление книг");
            System.out.println("2. Редактирование книг");
            System.out.println("3. Удаление книг");
            System.out.println("4. Список книг");
            System.out.println("5. Сортировка книг");
            System.out.println("6. Поиск книг");
            System.out.println("0. Возврат в меню");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    editBook();
                    break;
                case 3:
                    deleteBook();
                    break;
                case 4:
                    displayBookMenu();
                    break;
                case 5:
                    sortBookMenu();
                    break;
                case 6:
                    searchBookMenu();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\nОшибка: некорректный ввод.");
                    ConsoleUtil.pause(scanner);
            }
        } while (choice != 0);
    }

    private void addBook() {
        ConsoleUtil.clearConsole();
        System.out.println("======= МЕНЮ ДОБАВЛЕНИЯ КНИГ =======");
        int registrationNumber;
        do {
            registrationNumber = ConsoleUtil.inputPositiveInt(scanner, "" + "\nВведите регистрационный номер: ");
            if (!bookService.isRegistrationNumberUnique(registrationNumber)) {
                System.out.println("\nОшибка: книга с данным регистрационным номером уже существует.");
            } else {
                break;
            }
        } while (true);

        String author = ConsoleUtil.inputString(scanner,"Введите ФИО автора: ");
        String title = ConsoleUtil.inputString(scanner,"Введите название книги: ");
        int publicationYear = ConsoleUtil.inputChoice(scanner, "Введите год издания: ", 0, 2026);
        String publisher = ConsoleUtil.inputString(scanner, "Введите название издательства: ");
        int pageCount = ConsoleUtil.inputChoice(scanner, "Введите количество страниц: ", 1, 10000);
        boolean isBookInLibrary = ConsoleUtil.inputBookLocation(scanner, "Местонахождение книги (1 - в библиотеке, 0 - у читателя): ");

        int lastCardNumber = 0;
        if (!isBookInLibrary) {
            lastCardNumber = ConsoleUtil.inputLibraryCardNumber(scanner, "Введите последний номер читательского билета (6 цифр): ");
        }

        Book book = new BookBuilder()
                .setRegistrationNumber(registrationNumber)
                .setAuthor(author)
                .setTitle(title)
                .setPublicationYear(publicationYear)
                .setPublisher(publisher)
                .setPageCount(pageCount)
                .setLastLibraryCardNumber(lastCardNumber)
                .setIsBookInLibrary(isBookInLibrary)
                .build();

        bookService.addBook(book);
        System.out.println("\nКнига успешно добавлена.");
        ConsoleUtil.pause(scanner);
    }

    private void editBook() {
        ConsoleUtil.clearConsole();
        System.out.println("======= МЕНЮ РЕДАКТИРОВАНИЯ КНИГ =======\n");
        List<Book> list = bookService.getAllBooks();
        if (list.isEmpty()) {
            System.out.println("Список пуст.");
            ConsoleUtil.pause(scanner);
            return;
        }
        printShortBookList(list);
        int choice = ConsoleUtil.inputChoice(scanner, "\nВыберите книгу для редактирования (0 - возврат в меню): ", 0, list.size());
        if (choice == 0) {
            return;
        }

        Book book = list.get(choice - 1);
        System.out.println();
        book.setAuthor(ConsoleUtil.inputString(scanner, "Введите новые ФИО автора: "));
        book.setTitle(ConsoleUtil.inputString(scanner, "Введите новое название: "));
        do {
            int newRegistrationNumber = ConsoleUtil.inputPositiveInt(scanner, "Введите новый регистрационный номер: ");
            Book existing = bookService.searchByRegistrationNumber(newRegistrationNumber);
            if (existing != null && existing != book) {
                System.out.println("\nОшибка: книга с данным регистрационным номером уже существует.\n");
            } else {
                book.setRegistrationNumber(newRegistrationNumber);
                break;
            }
        } while (true);

        book.setPublicationYear(ConsoleUtil.inputChoice(scanner, "Введите новый год издания: ", 0, 2026));
        book.setPublisher(ConsoleUtil.inputString(scanner, "Введите новое издательство: "));
        book.setPageCount(ConsoleUtil.inputChoice(scanner, "Введите новое количество страниц: ", 1, 10000));

        boolean isBookInLibrary = ConsoleUtil.inputBookLocation(scanner, "Местонахождение книги (1 - в библиотеке, 0 - у читателя): ");
        book.setIsBookInLibrary(isBookInLibrary);
        if (!isBookInLibrary) {
            book.setLastLibraryCardNumber(ConsoleUtil.inputLibraryCardNumber(scanner, "Введите номер последнего читательского билета (6 цифр): "));
        }
        bookService.saveBook();
        System.out.println("\nКнига успешно отредактирована.");
        ConsoleUtil.pause(scanner);
    }

    private void deleteBook() {
        ConsoleUtil.clearConsole();
        System.out.println("======= МЕНЮ УДАЛЕНИЯ КНИГ =======\n");
        List<Book> list = bookService.getAllBooks();
        if (list.isEmpty()) {
            System.out.println("Список пуст.");
            ConsoleUtil.pause(scanner);
            return;
        }

        printShortBookList(list);
        int choice = ConsoleUtil.inputChoice(scanner, "\nВыберите книгу для удаления (0 - возврат в меню): ", 0, list.size());
        if (choice == 0) {
            return;
        }

        System.out.print("\nВы действительно желаете удалить данную книгу? (Y - подтверждение): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            bookService.deleteBook(choice - 1);
            System.out.println("\nКнига успешно удалена.");
        } else {
            System.out.println("\nУдаление книги отменено.");
        }
        ConsoleUtil.pause(scanner);
    }

    public void displayBookMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("========= МЕНЮ СПИСКА КНИГ =========\n");
            if (bookService.getAllBooks().isEmpty()) {
                System.out.println("Список пуст.");
                ConsoleUtil.pause(scanner);
                return;
            }
            System.out.println("1. Список всех книг");
            System.out.println("2. Список книг по вводимому с клавиатуры году выпуска");
            System.out.println("3. Список книг у читателей");
            System.out.println("0. Возврат в меню");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    displayAllBook();
                    break;
                case 2:
                    displayBookAfterPublisherYear();
                    break;
                case 3:
                    displayBookWithReader();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\nОшибка: некорректный ввод.");
                    ConsoleUtil.pause(scanner);
            }
        } while (choice != 0);
    }

    public void displayAllBook() {
        ConsoleUtil.clearConsole();
        System.out.println("======= СПИСОК ВСЕХ КНИГ =======\n");
        List<Book> list = bookService.getAllBooks();
        if (list.isEmpty()) {
            System.out.println("Список пуст.");
            ConsoleUtil.pause(scanner);
            return;
        }
        printBooks(list);
        ConsoleUtil.pause(scanner);
    }

    public void displayBookAfterPublisherYear() {
        ConsoleUtil.clearConsole();
        System.out.println("======= СПИСОК КНИГ ПОСЛЕ ЗАДАННОГО ГОДА =======\n");
        int year = ConsoleUtil.inputChoice(scanner, "Введите год выпуска книги: ", 0, 2026);
        List<Book> result = bookService.getBookAfterPublicationYear(year);
        if (result.isEmpty()) {
            System.out.println("Список пуст.");
        } else {
            System.out.println();
            printBooks(result);
        }
        ConsoleUtil.pause(scanner);
    }

    public void displayBookWithReader() {
        ConsoleUtil.clearConsole();
        System.out.println("======= СПИСОК КНИГ У ЧИТАТЕЛЕЙ =======\n");
        List<Book> result = bookService.getBooksWithReaders();
        if (result.isEmpty()) {
            System.out.println("Список пуст.");
        } else {
            printBooks(result);
        }
        ConsoleUtil.pause(scanner);
    }

    public void sortBookMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("======= МЕНЮ СОРТИРОВКИ КНИГ =======\n");
            if (bookService.getAllBooks().isEmpty()) {
                System.out.println("Список пуст.");
                ConsoleUtil.pause(scanner);
                return;
            }
            System.out.println("1. Сортировка книг по регистрационному номеру в порядке возрастания");
            System.out.println("2. Сортировка книг по автору в алфавитном порядке");
            System.out.println("3. Сортировка книг по году издания");
            System.out.println("0. Возврат в меню");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    bookService.sortBook(Comparator.comparingInt(Book::getRegistrationNumber));
                    System.out.println("\nКниги отсортированы по регистрационному номеру в порядке возрастания.");
                    ConsoleUtil.pause(scanner);
                    break;
                case 2:
                    bookService.sortBook(Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
                    System.out.println("\nКниги отсортированы по автору в алфавитном порядке.");
                    ConsoleUtil.pause(scanner);
                    break;
                case 3:
                    bookService.sortBook(Comparator.comparingInt(Book::getPublicationYear));
                    System.out.println("\nКниги отсортированы по году издания в порядке возрастания.");
                    ConsoleUtil.pause(scanner);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\nОшибка: некорректный ввод.");
                    ConsoleUtil.pause(scanner);
            }
        } while (choice != 0);
    }

    public void searchBookMenu() {
        int choice;
        do {
            ConsoleUtil.clearConsole();
            System.out.println("======= МЕНЮ ПОИСКА КНИГ =======\n");
            if (bookService.getAllBooks().isEmpty()) {
                System.out.println("Список пуст.");
                ConsoleUtil.pause(scanner);
                return;
            }
            System.out.println("1. Поиск книг по регистрационному номеру");
            System.out.println("2. Поиск книг по ФИО автора");
            System.out.println("3. Поиск книг по году издания");
            System.out.println("0. Возврат в меню");
            choice = ConsoleUtil.inputInt(scanner, "\nВаш выбор: ");

            switch (choice) {
                case 1:
                    searchBookByRegistrationNumber();
                    break;
                case 2:
                    searchByAuthor();
                    break;
                case 3:
                    searchByPublicationYear();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("\nОшибка: некорректный ввод.");
                    ConsoleUtil.pause(scanner);
            }
        } while (choice != 0);
    }

    private void searchBookByRegistrationNumber() {
        ConsoleUtil.clearConsole();
        System.out.println("======= ПОИСК КНИГ ПО РЕГИСТРАЦИОННОМУ НОМЕРУ =======\n");
        int regNumber = ConsoleUtil.inputPositiveInt(scanner, "Введите регистрационный номер: ");
        Book found = bookService.searchByRegistrationNumber(regNumber);
        if (found == null) {
            System.out.println("Список пуст.");
        } else {
            System.out.println("\n" + found);
            System.out.println("---------------------------------------------");
        }
        ConsoleUtil.pause(scanner);
    }

    private void searchByAuthor() {
        ConsoleUtil.clearConsole();
        System.out.println("======= ПОИСК КНИГ ПО ФИО АВТОРА =======\n");
        String author = ConsoleUtil.inputString(scanner, "Введите ФИО автора: ");
        List<Book> result = bookService.searchByAuthor(author);
        if (result.isEmpty()) {
            System.out.println("Список пуст.");
        } else {
            printBooks(result);
        }
        ConsoleUtil.pause(scanner);
    }

    private void searchByPublicationYear() {
        ConsoleUtil.clearConsole();
        System.out.println("======= ПОИСК КНИГ ПО ГОДУ ИЗДАНИЯ =======\n");
        int year = ConsoleUtil.inputChoice(scanner, "Введите год издания: ", 0, 2026);
        List<Book> result = bookService.searchByPublicationYear(year);
        if (result.isEmpty()) {
            System.out.println("Список пуст.");
        } else {
            System.out.println();
            printBooks(result);
        }
        ConsoleUtil.pause(scanner);
    }

    private void printBooks(List<Book> list) {
        for (int i = 0; i < list.size(); i++) {
            String bookDetails = list.get(i).toString().replace("\n", "\n\t");
            System.out.println((i + 1) + ".\t" + bookDetails);
            System.out.println("---------------------------------------------");
        }
    }

    private void printShortBookList(List<Book> list) {
        for (int i = 0; i < list.size(); i++) {
            Book book = list.get(i);
            System.out.println((i + 1) + ". \"" + book.getTitle() +
                    "\" (" + book.getPublicationYear() + "), " + book.getAuthor() +
                    " (регистрационный номер: " + book.getRegistrationNumber() + ")");

        }
    }
}
