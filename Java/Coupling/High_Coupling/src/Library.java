package src;
public class Library {
private Book book;   // Direct dependency → High Coupling

public Library(Book book) {
    this.book = book;
}

public void showBookDetails() {
    System.out.println("Book Title: " + book.getTitle());
    System.out.println("Released Year : " + book.getYear());
}
}