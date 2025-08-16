import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // ArrayList to store our tasks
        ArrayList<Task> tasks = new ArrayList<>();
        // Scanner to get user input
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1 -> addTask(tasks, scanner);
                case 2 -> viewTasks(tasks);
                case 3 -> markTaskAsDone(tasks, scanner);
                case 4 -> {
                    System.out.println("Goodbye! 👋");
                    return; // Exit the program
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void printMenu() {
        System.out.println("\n--- To-Do List Menu ---");
        System.out.println("1. Add a new task");
        System.out.println("2. View all tasks");
        System.out.println("3. Mark a task as done");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void addTask(ArrayList<Task> tasks, Scanner scanner) {
        System.out.print("Enter the task description: ");
        String description = scanner.nextLine();
        tasks.add(new Task(description));
        System.out.println("Task added successfully! ✅");
    }

    public static void viewTasks(ArrayList<Task> tasks) {
        System.out.println("\n--- Your Tasks ---");
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. Add one!");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                // We add 1 to i for a user-friendly 1-based index
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    public static void markTaskAsDone(ArrayList<Task> tasks, Scanner scanner) {
        viewTasks(tasks); // Show tasks so the user can choose
        if (tasks.isEmpty()) {
            return; // Nothing to mark
        }
        
        System.out.print("Enter the number of the task to mark as done: ");
        int taskNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (taskNumber > 0 && taskNumber <= tasks.size()) {
            tasks.get(taskNumber - 1).markAsDone(); // Subtract 1 to get the correct list index
            System.out.println("Task marked as done! 👍");
        } else {
            System.out.println("Invalid task number.");
        }
    }
}