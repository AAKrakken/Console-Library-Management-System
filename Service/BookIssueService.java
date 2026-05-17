package LibraryManagementSystem.Service;

import LibraryManagementSystem.Model.Book;
import LibraryManagementSystem.Model.Member;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class BookIssueService {

    BookService bookService;
    MemberService memberService;
    public static Map<String, Integer> issueDb = new HashMap<>(); // Book ISBN: MemberId

    public float calculateFine(LocalDateTime issueDate, LocalDateTime returnDate) {
        // 10 rs per day after 2 weeks.
        // no. of days in returnDate - issueDate > 14, fine = 14 - days * 10
        return 10f;
    }

    // issue book
    public void issueBook(String bookISBN, String memberName) {
        // Find book
        Book book = bookService.searchBookByISBN(bookISBN);
        if(book == null) {
            throw new RuntimeException("Book not found!");
        }

        // Find member
        Member member = memberService.findMemberByName(memberName);
        if(member == null) {
            throw new RuntimeException("Member not found!");
        }

        // Check book availability
        if(book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Book isn't available");
        }

        // Check member eligibility for renting book
        if(member.getIssuedCount() >= 3) {
            throw new RuntimeException("Member exceeds limit for renting books");
        }

        // Issue book
        // a. Reduce available for the book.
        book.setAvailableCopies(book.getAvailableCopies() - 1);

        // b. set member's issued count
        member.setIssuedCount(member.getIssuedCount() + 1);

        // c. Add an entry into issueDb
        issueDb.put(book.getBookISBN(), member.getMemberId());
    }

    public void returnBook(String bookISBN, String memberName) {

        // Find issued book in issueDb
        Book book = bookService.searchBookByISBN(bookISBN);
        if(book == null) {
            throw new RuntimeException("Book not found!");
        }

        // Find member
        Member member = memberService.findMemberByName(memberName);
        if(member == null) {
            throw new RuntimeException("Member not found!");
        }

        // Return book
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        member.setIssuedCount(member.getIssuedCount() + 1);
        issueDb.remove(bookISBN);
    }
}
