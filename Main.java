// Main.java
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            showMenu();

            try {
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // clear buffer

                switch (choice) {
                    case 1:
                        addTask(scanner);
                        break;

                    case 2:
                        markTaskCompleted(scanner);
                        break;

                    case 3:
                        displayAllTasks();
                        break;

                    case 4:
                        displayCompletedTasks();
                        break;

                    case 5:
                        displayPendingTasks();
                        break;

                    case 6:
                        System.out.println("Exiting program. Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Please select 1–6.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // clear invalid input
            }
        }

        scanner.close();
    }

    // Menu display
    private static void showMenu() {
        System.out.println("\n===== Smart Task Manager =====");
        System.out.println("1. Add New Task");
        System.out.println("2. Mark Task as Completed");
        System.out.println("3. Display All Tasks");
        System.out.println("4. Display Completed Tasks");
        System.out.println("5. Display Pending Tasks");
        System.out.println("6. Exit");
    }

    // Add task
    private static void addTask(Scanner scanner) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        System.out.print("Task type (1 = Work, 2 = Personal): ");
        int type = scanner.nextInt();
        scanner.nextLine();

        Task task;

        if (type == 1) {
            task = new WorkTask(title, description);
        } else if (type == 2) {
            task = new PersonalTask(title, description);
        } else {
            System.out.println("Invalid task type. Task not added.");
            return;
        }

        tasks.add(task);
        System.out.println("Task added successfully!");
    }

    // Mark task completed
    private static void markTaskCompleted(Scanner scanner) {
        try {
            displayAllTasks();

            if (tasks.isEmpty()) {
                return;
            }

            System.out.print("Enter task index to mark completed: ");
            int index = scanner.nextInt();

            if (index < 0 || index >= tasks.size()) {
                throw new TaskNotFoundException("Task index not found.");
            }

            tasks.get(index).setCompleted(true);
            System.out.println("Task marked as completed!");

        } catch (TaskNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
    }

    // Display all tasks
    private static void displayAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println("\nIndex: " + i);
            System.out.println(tasks.get(i).getDetails());
        }
    }

    // Display completed tasks
    private static void displayCompletedTasks() {
        boolean found = false;

        for (Task task : tasks) {
            if (task.isCompleted()) {
                System.out.println("\n" + task.getDetails());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No completed tasks found.");
        }
    }

    // Display pending tasks
    private static void displayPendingTasks() {
        boolean found = false;

        for (Task task : tasks) {
            if (!task.isCompleted()) {
                System.out.println("\n" + task.getDetails());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending tasks found.");
        }
    }
}
