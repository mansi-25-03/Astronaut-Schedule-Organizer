package observer;

import models.Task;

public class TaskConflictNotifier implements TaskObserver {
    @Override
    public void update(Task task, String message) {
        System.out.println("Notification: " + message + " -> " + task.getDescription());
    }
}
