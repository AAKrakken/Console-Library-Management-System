package LibraryManagementSystem.Model;

import java.time.LocalDateTime;

public class BookIssue {
    private int memberId;
    private String bookISBN;

    private LocalDateTime issueDate;
    private LocalDateTime returnDate;

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

}
