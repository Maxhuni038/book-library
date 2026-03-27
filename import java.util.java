import java.util.ArrayList;

public class Library implements LibraryOperations {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    @Override
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Libri u shtua me sukses!");
    }

    @Override
    public void removeBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                books.remove(b);
                System.out.println("Libri u fshi!");
                return;
            }
        }
        System.out.println("Libri nuk u gjet!");
    }

    @Override
    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Nuk ka libra ne biblioteke.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    @Override
    public void searchByTitle(String title) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Asnje liber nuk u gjet me kete titull.");
        }
    }

    @Override
    public void borrowBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (b.isAvailable()) {
                    b.setAvailable(false);
                    System.out.println("Libri u huazua!");
                } else {
                    System.out.println("Libri eshte i huazuar!");
                }
                return;
            }
        }
        System.out.println("Libri nuk u gjet!");
    }

    @Override
    public void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (!b.isAvailable()) {
                    b.setAvailable(true);
                    System.out.println("Libri u kthye!");
                } else {
                    System.out.println("Libri nuk ishte i huazuar!");
                }
                return;
            }
        }
        System.out.println("Libri nuk u gjet!");
    }
}