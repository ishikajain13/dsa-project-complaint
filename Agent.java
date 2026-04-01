package ComplaintRouting;

public class Agent {
    String id;
    String department;
    boolean available;
    String currentComplaintId;

    public Agent(String id, String department) {
        this.id = id;
        this.department = department;
        this.available = true;
        this.currentComplaintId = null;
    }
}
