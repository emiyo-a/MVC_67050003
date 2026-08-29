package frontend.View;

import java.util.List;
import Model.RoleChangeRequest;

public class RequestSummary {
    public void displaySummary(List<RoleChangeRequest> requests) {
        System.out.println("\nสรุปคำขอเปลี่ยนบทบาท");
        for (RoleChangeRequest req : requests) {
            System.out.println("คำขอ " + req.getId() + ": " + req.getRequesterId() + " เสนอให้ " + req.getTargetId() + 
                               " เปลี่ยนเป็น " + req.getNewRole());
            System.out.println("  สถานะ: " + req.getStatus());
            System.out.println("  เสียงโหวต -> อนุมัติ " + req.countApprove() + " | ไม่อนุมัติ " + req.countReject());
        }
    }
}
