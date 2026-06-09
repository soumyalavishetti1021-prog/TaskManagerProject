import java.io.*;
import java.util.*;

public class TaskManager {
    static ArrayList<Task> tasks = new ArrayList<>();
    static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        loadTasks();

        while (true) {
            System.out.println("\n===== Task Manager =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    tasks.add(new Task(title));
                    saveTasks();
                    break;

                case 2:
                    displayTasks();
                    break;

                case 3:
                    displayTasks();
                    System.out.print("Enter task number: ");
                    int update = sc.nextInt() - 1;
                    sc.nextLine();

                    if (update >= 0 && update < tasks.size()) {
                        System.out.print("New title: ");
                        tasks.set(update, new Task(sc.nextLine()));
                        saveTasks();
                    }
                    break;

                case 4:
                    displayTasks();
                    System.out.print("Enter task number: ");
                    int delete = sc.nextInt() - 1;

                    if (delete >= 0 && delete < tasks.size()) {
                        tasks.remove(delete);
                        saveTasks();
                    }
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    return;
            }
        }
    }

    static void displayTasks() {
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    static void saveTasks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.write(task.getTitle());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    static void loadTasks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                tasks.add(new Task(line));
            }
        } catch (IOException e) {
            System.out.println("No previous tasks found.");
        }
    }
}