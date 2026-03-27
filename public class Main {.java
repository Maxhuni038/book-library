public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book(1, "Java Basics", "John Doe", 2020, true));
        library.addBook(new Book(2, "OOP Concepts", "Jane Smith", 2019, true));
        library.addBook(new Book(3, "Data Structures", "Mark Lee", 2021, true));

        System.out.println("\n--- Te gjithe librat ---");
        library.showAllBooks();

        System.out.println("\n--- Kerkim sipas titullit ---");
        library.searchByTitle("Java Basics");

        System.out.println("\n--- Huazim libri ---");
        library.borrowBook(1);

        System.out.println("\n--- Tentim huazimi perseri ---");
        library.borrowBook(1);

        System.out.println("\n--- Kthim libri ---");
        library.returnBook(1);

        System.out.println("\n--- Fshirje libri ---");
        library.removeBook(2);

        System.out.println("\n--- Lista finale ---");
        library.showAllBooks();
    }
}