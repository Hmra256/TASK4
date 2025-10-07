public class Library {

    String name;
    int year;
    Book[] books;

    Library(String name, int year, Book[] books) {
        this.name = name;
        this.year = year;
        this.books = books;
    }

    void displayInfo(){
        System.out.println("The " + this.year + " "+ this.name);
        System.out.println("BOOKS AVAILABLE:");
        for (Book book : books){
            System.out.println(book.displayInfo());
            System.out.println("THE WORLD WIDE LIBRARY");
            System.out.println("To be continued in a few");
        }
    }
}
