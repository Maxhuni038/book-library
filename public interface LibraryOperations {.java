public interface LibraryOperations {
    void addBook(Book book);
    void removeBook(int id);
    void showAllBooks();
    void searchByTitle(String title);
    void borrowBook(int id);
    void returnBook(int id);
}