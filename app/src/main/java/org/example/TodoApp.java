package org.example;

import java.util.*;
import java.io.*;

public class TodoApp {

    static ArrayList<Task> tasks = new ArrayList<>();
    static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {

        loadTasks();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== TO-DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Completed");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task: ");
                    String title = sc.nextLine();

                    tasks.add(
                            new Task(
                                    title,
                                    false));

                    System.out.println("Task added.");
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    viewTasks();

                    System.out.print(
                            "Enter task number: ");

                    int num =
                            sc.nextInt();

                    if (num > 0 &&
                            num <= tasks.size()) {

                        tasks.get(
                                num - 1)
                                .markCompleted();

                        System.out.println(
                                "Task completed.");
                    }
                    break;

                case 4:
                    saveTasks();

                    System.out.println(
                            "Tasks saved.");

                    return;

                default:
                    System.out.println(
                            "Invalid choice.");
            }
        }
    }

    static void viewTasks() {

        if (tasks.isEmpty()) {

            System.out.println(
                    "No tasks.");
            return;
        }

        for (int i = 0;
             i < tasks.size();
             i++) {

            System.out.println(
                    (i + 1)
                            + ". "
                            + tasks.get(i));
        }
    }

    static void saveTasks() {

        try {

            PrintWriter writer =
                    new PrintWriter(
                            FILE_NAME);

            for (Task t : tasks) {

                writer.println(
                        t.saveFormat());
            }

            writer.close();

        } catch (Exception e) {

            System.out.println(
                    "Save error.");
        }
    }

    static void loadTasks() {

        File file =
                new File(
                        FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {

            Scanner fs =
                    new Scanner(file);

            while (
                    fs.hasNextLine()) {

                String line =
                        fs.nextLine();

                String[] parts =
                        line.split(",");

                tasks.add(
                        new Task(
                                parts[0],
                                Boolean.parseBoolean(
                                        parts[1])));
            }

            fs.close();

        } catch (Exception e) {

            System.out.println(
                    "Load error.");
        }
    }
}