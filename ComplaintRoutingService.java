package ComplaintRouting;
import java.util.*;

public class ComplaintRoutingService{
    Map<String,String> categoryMap = new HashMap<>();
    Map<String, PriorityQueue<Complaint>> departmentHeaps = new HashMap<>(); //minheap by deafult
    Map<String, List<Agent>> agentsByDepartment = new HashMap<>();
    Map<String, Complaint> complaints = new HashMap<>();

    int complaintCounter = 1;

    public ComplaintRoutingService(){
        categoryMap.put("water", "Water");
        categoryMap.put("electricity", "Electricity");
        categoryMap.put("road", "Road");
    }

    for (String dept : categoryMap.values()) {
        departmentHeaps.put(dept, new PriorityQueue<>((a, b) -> b.priority - a.priority)); //for max heap
    }

    //Add agents 
    addAgent(new Agent("A1", "Water"));
    addAgent(new Agent("A2", "Electricity"));
}
 void addAgent(Agent agent) {
    agentsByDepartment.putIfAbsent(agent.department, new ArrayList<>());
    agentsByDepartment.get(agent.department).add(agent);
}
public void submitComplaint(String text, String category, int priority) {

    String dept = categoryMap.getOrDefault(category.toLowerCase(), "General");

    String id = "C" + complaintCounter++;
    Complaint c = new Complaint(id, text, category, priority, dept);

    complaints.put(id, c);

    departmentHeaps.putIfAbsent(dept,
        new PriorityQueue<>((a, b) -> b.priority - a.priority));

    departmentHeaps.get(dept).add(c);

    System.out.println("Complaint added: " + id);

    attemptAssignment(dept);
}
