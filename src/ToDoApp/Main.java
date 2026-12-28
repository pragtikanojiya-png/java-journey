package ToDoApp;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

    public class Main {

        static ArrayList<Task> tasks = new ArrayList<>();
        static Scanner sc = new Scanner(System.in);

        static final String FILE_NAME = "tasks.txt";

        public static void main(String[] args) {

            loadTasks();

            while (true) {

                System.out.println("\n===== TO-DO CLI APP =====");
                System.out.println("1. Add Task");
                System.out.println("2. List Tasks");
                System.out.println("3. Complete Task");
                System.out.println("4. Delete Task");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");

                int choice;

                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                switch (choice) {

                    case 1:
                        addTask();
                        break;

                    case 2:
                        listTasks();
                        break;

                    case 3:
                        completeTask();
                        break;

                    case 4:
                        deleteTask();
                        break;

                    case 5:
                        saveTasks();
                        System.out.println("Tasks saved. Goodbye!");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }

        // Add new task
        static void addTask() {

            System.out.print("Enter task description: ");
            String description = sc.nextLine().trim();

            if (description.isEmpty() || description.contains("|")) {
                System.out.println("Invalid task description.");
                return;
            }

            int id = 1;

            for (Task task : tasks) {
                id = Math.max(id, task.getId() + 1);
            }

            Task task = new Task(id, description);

            tasks.add(task);

            saveTasks();

            System.out.println("Task added successfully!");
        }

        // Display all tasks
        static void listTasks() {

            if (tasks.isEmpty()) {
                System.out.println("No tasks available.");
                return;
            }

            System.out.println("\n----- YOUR TASKS -----");

            for (Task task : tasks) {

                String status = task.isCompleted() ? "Completed" : "Pending";

                System.out.println(
                        task.getId() + ". " +
                                task.getDescription() +
                                " [" + status + "]"
                );
            }
        }

        // Mark task as completed
        static void completeTask() {

            listTasks();

            if (tasks.isEmpty()) {
                return;
            }

            System.out.print("Enter task ID to complete: ");
            int id;

            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID.");
                return;
            }

            for (Task task : tasks) {

                if (task.getId() == id) {

                    if (task.isCompleted()) {
                        System.out.println("Task is already completed.");
                        return;
                    }

                    task.markCompleted();
                    saveTasks();

                    System.out.println("Task completed successfully!");
                    return;
                }
            }

            System.out.println("Task not found.");
        }

        // Delete task
        static void deleteTask() {

            listTasks();

            if (tasks.isEmpty()) {
                return;
            }

            System.out.print("Enter task ID to delete: ");
            int id;

            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID.");
                return;
            }

            for (int i = 0; i < tasks.size(); i++) {

                if (tasks.get(i).getId() == id) {

                    tasks.remove(i);
                    saveTasks();

                    System.out.println("Task deleted successfully!");
                    return;
                }
            }

            System.out.println("Task not found.");
        }

        // Save tasks into text file
        static void saveTasks() {

            try (BufferedWriter writer =
                         new BufferedWriter(new FileWriter(FILE_NAME))) {

                for (Task task : tasks) {
                    writer.write(task.toFileFormat());
                    writer.newLine();
                }

            } catch (IOException e) {
                System.out.println("Error saving tasks: " + e.getMessage());
            }
        }

        // Load tasks from text file
        static void loadTasks() {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            try (BufferedReader reader =
                         new BufferedReader(new FileReader(file))) {

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] data = line.split("\\|", 3);

                    if (data.length != 3) {
                        continue;
                    }

                    try {
                        int id = Integer.parseInt(data[0]);
                        String description = data[1];
                        boolean completed = Boolean.parseBoolean(data[2]);

                        if (description.isEmpty()) {
                            continue;
                        }

                        Task task = new Task(id, description);

                        if (completed) {
                            task.markCompleted();
                        }

                        tasks.add(task);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid task record.");
                    }
                }

            } catch (IOException e) {
                System.out.println("Error loading tasks: " + e.getMessage());
            }
        }
    }


