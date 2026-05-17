package LibraryManagementSystem.Service;

import LibraryManagementSystem.Model.Member;

import java.util.ArrayList;
import java.util.List;

public class MemberService {
    List<Member> membersList = new ArrayList<>();

    public Member findMemberById(int id) {
        return membersList.stream()
                .filter(member -> member.getMemberId() == id)
                .findFirst()
                .orElse(null);
    }

    public Member findMemberByName(String name) {
        return membersList.stream()
                .filter(member -> member.getMemberName().equals(name))
                .findFirst()
                .orElse(null);
    }

}
