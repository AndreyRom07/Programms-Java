public class Book {
    private int registrationNumber;
    private String author;
    private String title;
    private int publicationYear;
    private String publisher;
    private int pageCount;
    private int lastLibraryCardNumber;
    private boolean isBookInLibrary;

    public Book(BookBuilder builder) {
        this.registrationNumber = builder.registrationNumber;
        this.author = builder.author;
        this.title = builder.title;
        this.publicationYear = builder.publicationYear;
        this.publisher = builder.publisher;
        this.pageCount = builder.pageCount;
        this.lastLibraryCardNumber = builder.lastLibraryCardNumber;
        this.isBookInLibrary = builder.isBookInLibrary;
    }

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(int registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getLastLibraryCardNumber() {
        return lastLibraryCardNumber;
    }

    public void setLastLibraryCardNumber(int lastLibraryCardNumber) {
        this.lastLibraryCardNumber = lastLibraryCardNumber;
    }

    public boolean getIsBookInLibrary() {
        return isBookInLibrary;
    }

    public void setIsBookInLibrary(boolean isBookInLibrary) {
        this.isBookInLibrary = isBookInLibrary;
    }

    @Override
    public String toString() {
        String lastCardNumber = (lastLibraryCardNumber == 0) ? "отсутствует" : String.format("%06d", lastLibraryCardNumber);
        return
                "Регистрационный номер: " + registrationNumber +
                        "\nАвтор: " + author + "\nНазвание: " + title + "\nГод издания: " + publicationYear +
                        "\nИздательство: " + publisher + "\nКоличество страниц: " + pageCount +
                        "\nПоследний номер читательского билета: " + lastCardNumber +
                        "\nМестонахождение: " + (isBookInLibrary ? "в библиотеке" : "у читателя");
    }
}