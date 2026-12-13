public class BookBuilder {
    int registrationNumber;
    String author;
    String title;
    int publicationYear;
    String publisher;
    int pageCount;
    int lastLibraryCardNumber;
    boolean isBookInLibrary;

    public BookBuilder setRegistrationNumber(int registrationNumber) {
        this.registrationNumber = registrationNumber;
        return this;
    }

    public BookBuilder setAuthor(String author) {
        this.author = author;
        return this;
    }

    public BookBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public BookBuilder setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
        return this;
    }

    public BookBuilder setPublisher(String publisher) {
        this.publisher = publisher;
        return this;
    }

    public BookBuilder setPageCount(int pageCount) {
        this.pageCount = pageCount;
        return this;
    }

    public BookBuilder setLastLibraryCardNumber(int lastLibraryCardNumber) {
        this.lastLibraryCardNumber = lastLibraryCardNumber;
        return this;
    }

    public BookBuilder setIsBookInLibrary(boolean isBookInLibrary) {
        this.isBookInLibrary = isBookInLibrary;
        return this;
    }

    public Book build() {
        return new Book(this);
    }
}