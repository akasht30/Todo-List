package com.akash.todo;

//Main class with console interface
import java.util.*;
public class TodoListApp {
    private static TodoList todoList = new TodoList();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Welcome to Todo List Manager ===");
        
        // Add some sample tasks
        addSampleTasks();
        
        while (true) {
            showMenu();
            int choice = getIntInput("Enter your choice: ");
            handleMenuChoice(choice);
        }
    }
    
    private static void addSampleTasks() {
        todoList.addTask("Complete Java project", "Finish the todo list application with all features", Task.Priority.HIGH);
        todoList.addTask("Buy groceries", "Milk, bread, eggs, and fruits", Task.Priority.MEDIUM);
        todoList.addTask("Read a book", "Finish reading 'Clean Code' by Robert Martin", Task.Priority.LOW);
        System.out.println("Sample tasks added!\n");
    }
    
    private static void showMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. View Pending Tasks");
        System.out.println("4. View Completed Tasks");
        System.out.println("5. Mark Task as Completed");
        System.out.println("6. Mark Task as Incomplete");
        System.out.println("7. Update Task");
        System.out.println("8. Delete Task");
        System.out.println("9. Search Tasks");
        System.out.println("10. View Statistics");
        System.out.println("0. Exit");
    }
    
    private static void handleMenuChoice(int choice) {
        switch (choice) {
            case 1 -> addTask();
            case 2 -> todoList.viewAllTasks();
            case 3 -> todoList.viewPendingTasks();
            case 4 -> todoList.viewCompletedTasks();
            case 5 -> markTaskCompleted();
            case 6 -> markTaskIncomplete();
            case 7 -> updateTask();
            case 8 -> deleteTask();
            case 9 -> searchTasks();
            case 10 -> todoList.getStatistics();
            case 0 -> {
                System.out.println("Thank you for using Todo List Manager!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice. Please try again.");
        }
    }
    
    private static void addTask() {
        System.out.println("\n=== ADD NEW TASK ===");
        String title = getStringInput("Enter task title: ");
        String description = getStringInput("Enter task description: ");
        
        System.out.println("Select priority:");
        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");
        
        int priorityChoice = getIntInput("Enter priority (1-3): ");
        Task.Priority priority = switch (priorityChoice) {
            case 1 -> Task.Priority.LOW;
            case 2 -> Task.Priority.MEDIUM;
            case 3 -> Task.Priority.HIGH;
            default -> {
                System.out.println("Invalid priority, setting to Medium.");
                yield Task.Priority.MEDIUM;
            }
        };
        
        todoList.addTask(title, description, priority);
    }
    
    private static void markTaskCompleted() {
        int id = getIntInput("Enter task ID to mark as completed: ");
        todoList.markTaskCompleted(id);
    }
    
    private static void markTaskIncomplete() {
        int id = getIntInput("Enter task ID to mark as incomplete: ");
        todoList.markTaskIncomplete(id);
    }
    
    private static void updateTask() {
        int id = getIntInput("Enter task ID to update: ");
        System.out.println("Enter new task details:");
        String title = getStringInput("New title: ");
        String description = getStringInput("New description: ");
        
        System.out.println("Select new priority:");
        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");
        
        int priorityChoice = getIntInput("Enter priority (1-3): ");
        Task.Priority priority = switch (priorityChoice) {
            case 1 -> Task.Priority.LOW;
            case 2 -> Task.Priority.MEDIUM;
            case 3 -> Task.Priority.HIGH;
            default -> {
                System.out.println("Invalid priority, setting to Medium.");
                yield Task.Priority.MEDIUM;
            }
        };
        
        todoList.updateTask(id, title, description, priority);
    }
    
    private static void deleteTask() {
        int id = getIntInput("Enter task ID to delete: ");
        todoList.deleteTask(id);
    }
    
    private static void searchTasks() {
        String keyword = getStringInput("Enter search keyword: ");
        todoList.searchTasks(keyword);
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}