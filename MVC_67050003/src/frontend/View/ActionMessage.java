package frontend.View;

public class ActionMessage {
    public void showSuccess(String message) {
        System.out.println("Accepted " + message);
    }

    public void showError(String errorCause) {
        System.out.println("Rejected " + errorCause);
    }
}
