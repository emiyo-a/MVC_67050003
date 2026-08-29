package Model;

public class Decision {
    private String request_id;
    private String member_id;
    private DecisionResult result;

    public Decision(String request_id, String member_id, DecisionResult result) {
        this.request_id = request_id;
        this.member_id = member_id;
        this.result = result;
    }

    public String getRequestId() { return request_id; }
    public String getMemberId() { return member_id; }
    public DecisionResult getResult() { return result; }
}
