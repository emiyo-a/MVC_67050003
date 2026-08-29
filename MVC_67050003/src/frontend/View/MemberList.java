package frontend.View;

import java.util.List;
import Model.Member;

public class MemberList {
    public void displayMembers(List<Member> members) {
        System.out.println("\nรายชื่อสมาชิก");
        for (Member m : members) {
            System.out.println("รหัส: " + m.getId() + " | ชื่อ: " + m.getName() + 
                               " | บทบาท: " + m.getRole() + " | สถานะ Active: " + m.isActive());
        }
        System.out.println("-------------------");
    }
}
