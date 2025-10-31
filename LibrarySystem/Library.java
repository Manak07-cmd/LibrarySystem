import java.util.ArrayList;
import java.util.List;

public class Library {
    private String name;
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<IssueRecord> issueRecords = new ArrayList<>();

    public Library(String name) {
        this.name = name;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void issueBook(String bookId, String memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book != null && member != null && !book.isIssued()) {
            book.setIssued(true);
            IssueRecord record = new IssueRecord(book, member);
            issueRecords.add(record);
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book cannot be issued!");
        }
    }

    public void returnBook(String bookId) {
        for (IssueRecord record : issueRecords) {
            if (record.getBook().getId().equals(bookId) && record.getBook().isIssued()) {
                record.returnBook();
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Book not found in issue records!");
    }

    private Book findBook(String id) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    private Member findMember(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    public void showAllBooks() {
        System.out.println("\n--- Book List ---");
        for (Book b : books) {
            b.showBookInfo();
        }
    }

    public void showAllMembers() {
        System.out.println("\n--- Member List ---");
        for (Member m : members) {
            m.showMemberInfo();
        }
    }

    public void showAllRecords() {
        System.out.println("\n--- Issue Records ---");
        for (IssueRecord r : issueRecords) {
            r.showRecord();
        }
    }
}
