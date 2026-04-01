package ComplaintRouting;

public class Complaint{
    String id;
    String text;
    String category;
    String department;
    int priority;
    String status;
    String assignedAgentId;

    public Complaint(String id, String text, String category, int priority, String department) {
        this.id = id;
        this.text = text;
        this.category = category;
        this.priority = priority;
        this.department = department;
        this.status = "waiting";
        this.assignedAgentId = null;
    }
}
