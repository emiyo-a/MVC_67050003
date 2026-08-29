package Controller;

import frontend.View.ActionMessage;
import java.util.List;
import Model.*;

public class RequestController {
    private List<Member> members;
    private List<RoleChangeRequest> requests;
    private ActionMessage actionMessageView; 

    public RequestController(List<Member> members, List<RoleChangeRequest> requests) {
        this.members = members;
        this.requests = requests;
        this.actionMessageView = new ActionMessage();
    }
        
    public void createRequest(String requesterId, String targetId, Role newRole) {
        Member requester = findMemberById(requesterId);
        Member target = findMemberById(targetId);

        if (requester == null || target == null) {
            actionMessageView.showError("ปฏิเสธ ไม่พบสมาชิกในระบบ");
            return;
        }

        if (requesterId.equals(targetId)) {
            actionMessageView.showError("ปฏิเสธ ผู้เสนอไม่สามารถเป็นสมาชิกเป้าหมายของคำขอตนเอง");
            return;
        }

        for (RoleChangeRequest req : requests) {
            if (req.getTargetId().equals(targetId) && req.getStatus() == RequestStatus.PENDING) {
                actionMessageView.showError("ปฏิเสธ: " + targetId + " มีคำขอที่รอพิจารณาอยู่แล้ว");
                return;
            }
        }

        // make request id
        String newId = "C0" + (requests.size() + 1);
        RoleChangeRequest newRequest = new RoleChangeRequest(newId, requesterId, targetId, newRole, RequestStatus.PENDING);
        requests.add(newRequest);
        
        actionMessageView.showSuccess("สร้างคำขอสำเร็จ คำขอใหม่อยู่ในสถานะ 'รอพิจารณา'");
    }

    private Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getId().equals(id)) return m;
        }
        return null;
    }

    public void submitDecision(String requestId, String voterId, DecisionResult result) {
        RoleChangeRequest targetRequest = null;

        for (RoleChangeRequest req : requests) {
            if (req.getId().equals(requestId)) {
                targetRequest = req;
                break;
            }
        }

        if (targetRequest == null) {
            actionMessageView.showError("ไม่พบรหัสคำขอ: " + requestId);
            return;
        }

        if (targetRequest.getStatus() != RequestStatus.PENDING) {
            actionMessageView.showError("ปฏิเสธ: คำขอนี้สิ้นสุดไปแล้ว");
            return;
        }

        // ห้ามผู้เสนอและเป้าหมายลงความเห็นเอง
        if (voterId.equals(targetRequest.getTargetId())) {
            actionMessageView.showError("ปฏิเสธ เพราะ " + voterId + " เป็นสมาชิกเป้าหมายของ " + requestId);
            return;
        }
        if (voterId.equals(targetRequest.getRequesterId())) {
            actionMessageView.showError("ปฏิเสธ เพราะ " + voterId + " เป็นผู้เสนอของ " + requestId);
            return;
        }

        // ดักการโหวตซ้ำ
        for (Decision d : targetRequest.getDecisions()) {
            if (d.getMemberId().equals(voterId)) {
                actionMessageView.showError("ปฏิเสธ: สมาชิก " + voterId + " ลงความเห็นต่อคำขอนี้ไปแล้ว");
                return;
            }
        }

        targetRequest.addDecision(voterId, result);

        // check vote count
        if (targetRequest.isResolved()) {
                Member target = findMemberById(targetRequest.getTargetId());

                if (targetRequest.countApprove() >= 2) {
                    targetRequest.setStatus(RequestStatus.APPROVED);
                    if (target != null) {
                        target.setRole(targetRequest.getNewRole());
                    }
                    actionMessageView.showSuccess("เป็นเสียงอนุมัติที่ 2; " + requestId + " เป็น 'อนุมัติแล้ว' และ " + targetRequest.getTargetId() + " เปลี่ยนบทบาทเป็น " + targetRequest.getNewRole());
                } else {
                    // T4: ดึงบทบาทเดิม (target.getRole()) มาแสดง
                    targetRequest.setStatus(RequestStatus.REJECTED);
                    String currentRole = (target != null) ? target.getRole().toString() : "";
                    actionMessageView.showSuccess("เป็นเสียงไม่อนุมัติที่ 2; " + requestId + " เป็น 'ไม่อนุมัติ' และ " + targetRequest.getTargetId() + " ยังคงบทบาท " + currentRole);
                }
            } else {
                actionMessageView.showSuccess("บันทึกความเห็นสำเร็จ");
        }
    }

    public void cancelRequest(String requestId, String requesterId) {
        RoleChangeRequest targetRequest = null;

        for (RoleChangeRequest req : requests) {
            if (req.getId().equals(requestId)) {
                targetRequest = req;
                break;
            }
        }

        if (targetRequest == null) {
            actionMessageView.showError("ไม่พบคำขอ " + requestId);
            return;
        }

        if (targetRequest.getStatus() != RequestStatus.PENDING) {
            actionMessageView.showError("ปฏิเสธ คำขอนี้ไม่ได้อยู่ในระหว่างรอพิจารณา");
            return;
        }

        if (!targetRequest.getRequesterId().equals(requesterId)) {
            actionMessageView.showError("ปฏิเสธ เฉพาะผู้เสนอ (" + targetRequest.getRequesterId() + ") เท่านั้นที่ยกเลิกคำขอนี้ได้");
            return;
        }

        if (!targetRequest.getDecisions().isEmpty()) {
            actionMessageView.showError("ปฏิเสธ ไม่สามารถยกเลิกได้เนื่องจากมีการลงความเห็นแล้ว");
            return;
        }

        targetRequest.cancel(); 
        actionMessageView.showSuccess("ยกเลิกสำเร็จ");
        }
    }
