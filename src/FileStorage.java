import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static FileStorage instance;
    private static final String USERS_FILE = "users.bin";
    private static final String BOOKS_FILE = "books.bin";

    private FileStorage() {

    }

    public static FileStorage getInstance() {
        if (instance == null) {
            instance = new FileStorage();
        }
        return instance;
    }

    public List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return users;
        }

        try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {
            int count = dis.readInt();
            for (int i = 0; i < count; i++) {
                String login = dis.readUTF();
                String password = dis.readUTF();
                int role = dis.readInt();
                users.add(new User(login, password, role));
            }
        } catch (IOException e) {
            System.out.println("\nОшибка: не удалось загрузить данные пользователей из файла.");
        }
        return users;
    }

    public void saveUsers(List<User> users) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(USERS_FILE))) {
            dos.writeInt(users.size());
            for (User user : users) {
                dos.writeUTF(user.getLogin());
                dos.writeUTF(user.getPassword());
                dos.writeInt(user.getRole());
            }
        } catch (IOException e) {
            System.out.println("\nОшибка: не удалось сохранить данные пользователей в файл.");
        }
    }

    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        if (!file.exists()) {
            return books;
        }

        try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {
            int count = dis.readInt();
            for (int i = 0; i < count; i++) {
                Book book = new BookBuilder()
                        .setRegistrationNumber(dis.readInt())
                        .setAuthor(dis.readUTF())
                        .setTitle(dis.readUTF())
                        .setPublicationYear(dis.readInt())
                        .setPublisher(dis.readUTF())
                        .setPageCount(dis.readInt())
                        .setLastLibraryCardNumber(dis.readInt())
                        .setIsBookInLibrary(dis.readBoolean())
                        .build();
                books.add(book);
            }
        } catch (IOException e) {
            System.out.println("\nОшибка: не удалось загрузить данные книг из файла.");
        }
        return books;
    }

    public void saveBooks(List<Book> books) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(BOOKS_FILE))) {
            dos.writeInt(books.size());
            for (Book book : books) {
                dos.writeInt(book.getRegistrationNumber());
                dos.writeUTF(book.getAuthor());
                dos.writeUTF(book.getTitle());
                dos.writeInt(book.getPublicationYear());
                dos.writeUTF(book.getPublisher());
                dos.writeInt(book.getPageCount());
                dos.writeInt(book.getLastLibraryCardNumber());
                dos.writeBoolean(book.getIsBookInLibrary());
            }
        } catch (IOException e) {
            System.out.println("\nОшибка: не удалось сохранить данные книг в файл.");
        }
    }
}