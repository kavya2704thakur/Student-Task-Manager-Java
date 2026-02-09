import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskService service = new TaskService();

        while (true) {
            System.out.println("\n===== STUDENT TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    service.addTask(title);
                    break;

                case 2:
                    service.showTasks();
                    break;

                case 3:
                    System.out.print("Enter task id: ");
                    int id = sc.nextInt();
                    service.markComplete(id);
                    break;

                case 4:
                    System.out.print("Enter task id: ");
                    int delId = sc.nextInt();
                    service.deleteTask(delId);
                    break;

                case 5:
                    System.out.println("👋 Exiting... Bye!");
                    return;

                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}
