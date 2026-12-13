import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookService {
    private final List<Book> books;
    private final FileStorage storage;

    public BookService() {
        this.storage = FileStorage.getInstance();
        this.books = storage.loadBooks();
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public boolean isRegistrationNumberUnique(int registrationNumber) {
        for (Book book : books) {
            if (book.getRegistrationNumber() == registrationNumber) {
                return false;
            }
        }
        return true;
    }

    public void addBook(Book book) {
        books.add(book);
        storage.saveBooks(books);
    }

    public void saveBook() {
        storage.saveBooks(books);
    }

    public void deleteBook(int index) {
        books.remove(index);
        storage.saveBooks(books);
    }

    public void sortBook(Comparator<Book> strategy) {
        books.sort(strategy);
        storage.saveBooks(books);
    }

    public Book searchByRegistrationNumber(int registrationNumber) {
        for (Book book : books) {
            if (book.getRegistrationNumber() == registrationNumber) {
                return book;
            }
        }
        return null;
    }

    public List<Book> searchByAuthor(String authorQuery) {
        List<Book> result = new ArrayList<>();
        String lowerQuery = authorQuery.toLowerCase();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(lowerQuery)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> searchByPublicationYear(int year) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getPublicationYear() == year) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> getBookAfterPublicationYear(int year) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getPublicationYear() > year) {
                result.add(book);
            }
        }
        result.sort(Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
        return result;
    }

    public List<Book> getBooksWithReaders() {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (!book.getIsBookInLibrary()) {
                result.add(book);
            }
        }
        return result;
    }
}