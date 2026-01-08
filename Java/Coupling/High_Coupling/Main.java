import src.*;
public class Main{
public static void main(String[] args) {

    Book book = new Book("Those Three Bears",1997);
    Library library = new Library(book);

    library.showBookDetails();
}
}