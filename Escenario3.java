import java.util.PriorityQueue;
class Task {
    int priority;
    long timestamp; 
    String name;
    public Task(int priority, long timestamp, String name) {
        this.priority = priority;
        this.timestamp = timestamp;
        this.name = name;
    }
}
public class Escenario3 {
    public static void main(String[] args) {
        PriorityQueue<Task> tasks = new PriorityQueue<>(
            (t1, t2) -> {
                if (t1.priority != t2.priority) {
                    return t2.priority - t1.priority;
                }
                return Long.compare(t1.timestamp, t2.timestamp);
            }
        );
        long time = 0;
        tasks.add(new Task(2, time++, "Task 1"));
        tasks.add(new Task(11, time++, "Task 2"));
        tasks.add(new Task(5, time++, "Task 3"));
        tasks.add(new Task(2, time++, "Task 4"));
        while (!tasks.isEmpty()) {
            Task current = tasks.remove();
            System.out.println("Processing: " + current.name +" Priority: " + current.priority);
        }
    }
}