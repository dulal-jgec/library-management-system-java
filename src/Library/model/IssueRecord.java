package Library.model;

import java.time.LocalDate;

public class IssueRecord {

    private int recordId;
    private int bookId;
    private int memberId;
    private LocalDate issueDate;
    private LocalDate returnDate; // null if not returned

    public IssueRecord(int recordId, int bookId, int memberId) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
        this.returnDate = null;
    }

    public int getRecordId() {
        return recordId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    // ✅ setters added (REQUIRED for JDBC)
    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void markReturned() {
        this.returnDate = LocalDate.now();
    }
}
