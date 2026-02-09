import java.util.ArrayList;

public class TaskService {

    ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title) {
        int id = tasks.size() + 1;
        tasks.add(new Task(id, title));
        System.out.println("✅ Task added successfully");
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("⚠️ No tasks available");
            return;
        }

        for (Task t : tasks) {
            System.out.println(
                t.id + ". " + t.title +
                " [" + (t.isCompleted ? "Done" : "Pending") + "]"
            );
        }
    }

    public void markComplete(int id) {
        for (Task t : tasks) {
            if (t.id == id) {
                t.isCompleted = true;
                System.out.println("✅ Task marked as completed");
                return;
            }
        }
        System.out.println("❌ Task not found");
    }

    public void deleteTask(int id) {
        tasks.removeIf(t -> t.id == id);
        System.out.println("🗑️ Task deleted");
    }
}
