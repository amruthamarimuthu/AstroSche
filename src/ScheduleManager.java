import java.util.*;

class Task {
    String description;
    String startTime;
    String endTime;
    String priority;

    Task(String description, String startTime, String endTime, String priority) {
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return startTime + " - " + endTime + ": " + description + " [" + priority + "]";
    }
}

public class ScheduleManager {
    private static final List<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Astronaut Daily Schedule ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter description: ");
                String desc = sc.nextLine();
                System.out.print("Enter start time (HH:MM): ");
                String start = sc.nextLine();
                System.out.print("Enter end time (HH:MM): ");
                String end = sc.nextLine();
                System.out.print("Enter priority (High/Medium/Low): ");
                String priority = sc.nextLine();

                Task t = new Task(desc, start, end, priority);
                tasks.add(t);
                System.out.println("✅ Task added successfully!");

            } else if (choice == 2) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks scheduled.");
                } else {
                    tasks.sort(Comparator.comparing(task -> task.startTime));
                    for (Task t : tasks) {
                        System.out.println(t);
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter task description to remove: ");
                String desc = sc.nextLine();
                boolean removed = tasks.removeIf(t -> t.description.equalsIgnoreCase(desc));
                if (removed) {
                    System.out.println("✅ Task removed.");
                } else {
                    System.out.println("❌ Task not found.");
                }

            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
