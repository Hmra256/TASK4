//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Book book1 = new Book("The Fellow of the Ring", 423);
        Book book2 = new Book("The Two Towers", 352);
        Book book3 = new Book("The Return of the King", 416);
        Book book4 = new Book("The lost city", 310);
        Book book5 = new Book("The betrayal in the city", 310);

        Book[] books = {book1, book2, book3,book4};

        Library library = new Library("NYC Public Library", 1897, books);

        library.displayInfo();

    }
}