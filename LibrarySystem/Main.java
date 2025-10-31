public class Main {
    public static void main(String[] args) {
        Library library = new Library("City Library");

        // Add books
        library.addBook(new Book("B101", "Java Basics", "James Gosling"));
        library.addBook(new Book("B102", "OOP Concepts", "Bjarne Stroustrup"));

        // Add members
        library.addMember(new StudentMember("S001", "Alice", "CS"));
        library.addMember(new FacultyMember("F001", "Dr. John", "Computer Science"));

        // Display all data
        library.showAllBooks();
        library.showAllMembers();

        // Issue and return books
        library.issueBook("B101", "S001");
        library.showAllRecords();

        library.returnBook("B101");
        library.showAllRecords();
    }
}