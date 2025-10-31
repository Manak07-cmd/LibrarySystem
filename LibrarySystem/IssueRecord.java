public class IssueRecord {
    private Book book;
    private Member member;
    private boolean returned;

    public IssueRecord(Book book, Member member) {
        this.book = book;
        this.member = member;
        this.returned = false;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public void returnBook() {
        this.returned = true;
        book.setIssued(false);
    }

    public boolean isReturned() {
        return returned;
    }

    public void showRecord() {
        System.out.println("Book: " + book.getTitle() + " | Member: " + member.getName() + " | Returned: " + returned);
    }
}

