package Model;

import java.util.ArrayList;
import java.util.List;

public class RoleChangeRequest {
    private String id;
    private String requester_id;
    private String target_id;
    private Role new_role;
    private RequestStatus status;
    private List<Decision> decisions;

    public RoleChangeRequest(String id, String requester_id, String target_id, Role new_role, RequestStatus status) {
        this.id = id;
        this.requester_id = requester_id;
        this.target_id = target_id;
        this.new_role = new_role;
        this.status = status;
        this.decisions = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getRequesterId() { return requester_id; }
    public String getTargetId() { return target_id; }
    public Role getNewRole() { return new_role; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    public List<Decision> getDecisions() { return decisions; }

    // R3: เพิ่มผลโหวต
    public void addDecision(String memberId, DecisionResult result) {
        this.decisions.add(new Decision(this.id, memberId, result));
    }

    // นับจำนวนเสียง APPROVE
    public int countApprove() {
        int count = 0;
        for (Decision d : decisions) {
            if (d.getResult() == DecisionResult.APPROVE) count++;
        }
        return count;
    }

    // นับจำนวนเสียง REJECT
    public int countReject() {
        int count = 0;
        for (Decision d : decisions) {
            if (d.getResult() == DecisionResult.REJECT) count++;
        }
        return count;
    }

    // R4: เช็กว่าสรุปผลได้หรือยัง (ครบ 2 เสียง)
    public boolean isResolved() {
        return countApprove() >= 2 || countReject() >= 2;
    }

    // R5: ยกเลิกคำขอ
    public void cancel() {
        this.status = RequestStatus.CANCELED;
    }
}
