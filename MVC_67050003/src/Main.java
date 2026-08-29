import java.util.ArrayList;
import java.util.List;

import Controller.RequestController;
import Model.*;

public class Main {
    public static void main(String[] args) {
        List<Member> memberList = new ArrayList<>();
        List<RoleChangeRequest> requestList = new ArrayList<>();

        // Input data from seed_data
        memberList.add(new Member("M01", "Member1", Role.PRODUCER, true));
        memberList.add(new Member("M02", "Member2", Role.FINANCE, true));
        memberList.add(new Member("M03", "Member3", Role.EDITOR, true));
        memberList.add(new Member("M04", "Member4", Role.CREATOR, true));
        memberList.add(new Member("M05", "Member5", Role.FINANCE, true));

        RoleChangeRequest c01 = new RoleChangeRequest("C01", "M03", "M02", Role.EDITOR, RequestStatus.PENDING);
        c01.addDecision("M05", DecisionResult.APPROVE);
        requestList.add(c01);

        RoleChangeRequest c02 = new RoleChangeRequest("C02", "M01", "M03", Role.CREATOR, RequestStatus.PENDING);
        c02.addDecision("M04", DecisionResult.REJECT);
        requestList.add(c02);

        RoleChangeRequest c03 = new RoleChangeRequest("C03", "M03", "M05", Role.PRODUCER, RequestStatus.PENDING);
        requestList.add(c03);

        RoleChangeRequest c04 = new RoleChangeRequest("C04", "M02", "M05", Role.CREATOR, RequestStatus.PENDING);
        c04.addDecision("M01", DecisionResult.APPROVE);
        c04.addDecision("M03", DecisionResult.APPROVE);
        c04.setStatus(RequestStatus.APPROVED);
        requestList.add(c04);

        RequestController controller = new RequestController(memberList, requestList);

        System.out.println("\n--- T1 ---");
        controller.createRequest("M05", "M01", Role.EDITOR);

        System.out.println("\n--- T2 ---");
        controller.createRequest("M03", "M01", Role.CREATOR);

        System.out.println("\n--- T3 ---");
        controller.submitDecision("C01", "M04", DecisionResult.APPROVE);

        System.out.println("\n--- T4 ---");
        controller.submitDecision("C02", "M05", DecisionResult.REJECT);

        System.out.println("\n--- T5 ---");
        controller.cancelRequest("C03", "M03");

        System.out.println("\n--- T6 ---");
        controller.submitDecision("C04", "M05", DecisionResult.APPROVE);
    
    }
}