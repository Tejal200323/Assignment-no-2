public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library("City Library");

        Book book1 = new Book(101, "Harry Potter", "J.K. Rowling");
        Book book2 = new Book(102, "Five Point Someone", "Chetan Bhagat");

        library.addBook(book1);
        library.addBook(book2);

        library.displayTotalBooks();
    }
}

class Book {
    private int bookId;
    private String title;
    private String author;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Library {
    private String libraryName;
    private static int totalBooks = 0;

    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    public void addBook(Book b) {
        totalBooks++;
    }

    public void displayTotalBooks() {
        System.out.println("Total Books in " + libraryName + ": " + totalBooks);
    }
}

