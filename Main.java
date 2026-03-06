import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TodoList todoList = new TodoList();
        boolean running = true;

        while (running) {

            System.out.println("\nTodo List Menu");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Quit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task description: ");
                    String task = scanner.nextLine();
                    todoList.addTask(task);
                    break;

                case 2:
                    todoList.displayTasks();
                    break;

                case 3:
                    todoList.displayTasks();
                    System.out.print("Enter task number to remove: ");
                    int index = scanner.nextInt() - 1;
                    todoList.removeTask(index);
                    break;

                case 4:
                    running = false;
                    break;

                default:
                    System.out.println("Wrong choice.");
            }
        }

        scanner.close();
        System.out.println("Done!");
    }
}
