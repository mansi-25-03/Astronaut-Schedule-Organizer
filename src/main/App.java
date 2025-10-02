import factory.TaskFactory;
import manager.ScheduleManager;
import models.Task;
import observer.TaskConflictNotifier;
import utils.TimeUtils;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ScheduleManager manager = ScheduleManager.getInstance();
        manager.addObserver(new TaskConflictNotifier());

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Astronaut Daily Schedule Organizer ---");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter start time (HH:MM): ");
                    String start = sc.nextLine();
                    if (!TimeUtils.isValidTime(start)) {
                        System.out.println("Error: Invalid time format.");
                        break;
                    }

                    System.out.print("Enter end time (HH:MM): ");
                    String end = sc.nextLine();
                    if (!TimeUtils.isValidTime(end)) {
                        System.out.println("Error: Invalid time format.");
                        break;
                    }

                    System.out.print("Enter priority (Low/Medium/High): ");
                    String prio = sc.nextLine();

                    try {
                        Task task = TaskFactory.createTask(desc, start, end, prio);
                        manager.addTask(task);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "2":
                    System.out.print("Enter description to remove: ");
                    String rem = sc.nextLine();
                    manager.removeTask(rem);
                    break;

                case "3":
                    manager.viewTasks();
                    break;

                case "4":
                    exit = true;
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        sc.close();
    }
}
