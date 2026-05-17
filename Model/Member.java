package LibraryManagementSystem.Model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class Member implements Serializable {
    private int memberId;
    private String memberName;
    private String memberEmail;
    private LocalDateTime joiningDateTime;
    private LocalDateTime lastRentalDateTime;
    private int issuedCount;

    public Member(LocalDateTime joiningDateTime, LocalDateTime lastRentalDateTime, String memberEmail, int memberId, String memberName) {
        this.joiningDateTime = joiningDateTime;
        this.lastRentalDateTime = lastRentalDateTime;
        this.memberEmail = memberEmail;
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public LocalDateTime getJoiningDateTime() {
        return joiningDateTime;
    }

    public LocalDateTime getLastRentalDateTime() {
        return lastRentalDateTime;
    }

    public String getMemberEmail() {
        return memberEmail;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public int getIssuedCount() {
        return this.issuedCount;
    }

    public void setIssuedCount(int issuedCount) {
        this.issuedCount = issuedCount;
    }
}
