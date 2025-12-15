package Library.service;

import Library.service.FineService;
import java.time.LocalDate;

import Library.dao.BookDAO;
import Library.dao.MemberDAO;
import Library.dao.IssueRecordDAO;

import java.util.List;

import Library.model.Book;
import Library.model.Member;
import Library.model.IssueRecord;

public class Library {

    // private List<Book> books;
    private BookDAO bookDAO = new BookDAO();

    // private List<Member> members;
    private MemberDAO memberDAO = new MemberDAO();

    // private List<IssueRecord> records;
    private IssueRecordDAO issueRecordDAO = new IssueRecordDAO();

    private int recordCounter = 1;

    public Library() {
        // old list-based constructor removed
    }

    // ---------------- BOOK OPERATIONS ----------------//

    public void addBook(Book book) {
        bookDAO.addBook(book);
    }

    public Book findBookById(int bookId) {
        return bookDAO.getBookById(bookId);
    }

    // ---------------- MEMBER OPERATIONS ----------------//

    public void addMember(Member member) {
        memberDAO.addMember(member);
    }

    public Member findMemberById(int memberId) {
        return memberDAO.getMemberById(memberId);
    }

    //--------------- ISSUE BOOK -----------------

    public boolean issueBook(int bookId, int memberId) {

        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (book == null || member == null) {
            return false;
        }

        if (book.issIssued() || member.hasIssuedBook()) {
            return false;
        }

        bookDAO.updateIssueStatus(bookId, true);
        memberDAO.updateIssuedBook(memberId, bookId);

        IssueRecord record = new IssueRecord(recordCounter++, bookId, memberId);
        issueRecordDAO.addIssueRecord(record);

        return true;
    }

    //------------------------- RETURN BOOK ---------------------------

    public boolean returnBook(int bookId, int memberId, String memberType) {

        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (book == null || member == null) {
            return false;
        }

        if (!book.issIssued() || !member.hasIssuedBook()) {
            return false;
        }

        bookDAO.updateIssueStatus(bookId, false);
        memberDAO.updateIssuedBook(memberId, null);

        issueRecordDAO.markReturnedByBook(bookId, LocalDate.now());

        FineService fineService = new FineService();
        double fine = fineService.calculateFine(
                memberType,
                LocalDate.now().minusDays(10),
                LocalDate.now()
        );

        System.out.println("Fine to be paid: ₹" + fine);
        return true;
    }

    //--------------------- DISPLAY --------------------------------//

    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }

    public List<IssueRecord> getAllRecords() {
        return issueRecordDAO.getAllRecords();
    }
}
