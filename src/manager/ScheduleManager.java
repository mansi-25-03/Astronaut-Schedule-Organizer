package manager;

import factory.TaskFactory;
import models.Task;
import observer.TaskConflictNotifier;
import observer.TaskObserver;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks;
    private List<TaskObserver> observers;

    private ScheduleManager() {
        tasks = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public static ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    public void addObserver(TaskObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Task task, String message) {
        for (TaskObserver observer : observers) {
            observer.update(task, message);
        }
    }

    public void addTask(Task task) {
        for (Task t : tasks) {
            if (isOverlap(t, task)) {
                notifyObservers(task, "Task conflicts with existing task \"" + t.getDescription() + "\"");
                System.out.println("Error: Task conflicts with existing task \"" + t.getDescription() + "\".");
                return;
            }
        }
        tasks.add(task);
        System.out.println("Task added successfully. No conflicts.");
    }

    public void removeTask(String description) {
        Task taskToRemove = tasks.stream()
                .filter(t -> t.getDescription().equalsIgnoreCase(description))
                .findFirst()
                .orElse(null);

        if (taskToRemove == null) {
            System.out.println("Error: Task not found.");
        } else {
            tasks.remove(taskToRemove);
            System.out.println("Task removed successfully.");
        }
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }

        tasks.stream()
                .sorted(Comparator.comparing(Task::getStartTime))
                .forEach(System.out::println);
    }

    private boolean isOverlap(Task t1, Task t2) {
        return !(t2.getEndTime().isBefore(t1.getStartTime()) || t2.getStartTime().isAfter(t1.getEndTime()));
    }
}
