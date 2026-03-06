import java.util.ArrayList;

public class TodoList {

    private ArrayList<TodoTask> tasks;

 /* Tasks are in arraylist */
    public TodoList() {
        tasks = new ArrayList<>();
    }

/* Add Task */
    public void addTask(String description) {
        tasks.add(new TodoTask(description));
    }

/* Remove Task */
    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        }
    }

/* If the task is empty print no task available */
    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
}
