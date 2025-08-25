package com.akash.todo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

//TodoList class to manage tasks
public class TodoList {
	private List<Task> tasks;

	public TodoList() {
		this.tasks = new ArrayList<>();
	}

	public void addTask(String title, String description, Task.Priority priority) {
		Task task = new Task(title, description, priority);
		tasks.add(task);
		System.out.println("Task added successfully! ID: " + task.getId());
	}

	public void viewAllTasks() {
		if (tasks.isEmpty()) {
			System.out.println("No tasks found.");
			return;
		}

		System.out.println("\n=== ALL TASKS ===");
		for (Task task : tasks) {
			System.out.println(task);
			System.out.println();
		}
	}

	public void viewPendingTasks() {
		List<Task> pendingTasks = tasks.stream()
				.filter(task -> !task.isCompleted())
				.sorted(Comparator.comparing((Task t) -> t.getPriority().getValue()).reversed())
				.toList();

		if (pendingTasks.isEmpty()) {
			System.out.println("No pending tasks found.");
			return;
		}

		System.out.println("\n=== PENDING TASKS ===");
		for (Task task : pendingTasks) {
			System.out.println(task);
			System.out.println();
		}
	}

	public void viewCompletedTasks() {
		List<Task> completedTasks = tasks.stream()
				.filter(Task::isCompleted)
				.sorted(Comparator.comparing(Task::getCompletedAt).reversed())
				.toList();

		if (completedTasks.isEmpty()) {
			System.out.println("No completed tasks found.");
			return;
		}

		System.out.println("\n=== COMPLETED TASKS ===");
		for (Task task : completedTasks) {
			System.out.println(task);
			System.out.println();
		}
	}

	public void markTaskCompleted(int id) {
		Task task = findTaskById(id);
		if (task != null) {
			if (task.isCompleted()) {
				System.out.println("Task is already completed.");
			} else {
				task.markCompleted();
				System.out.println("Task marked as completed!");
			}
		} else {
			System.out.println("Task with ID " + id + " not found.");
		}
	}

	public void markTaskIncomplete(int id) {
		Task task = findTaskById(id);
		if (task != null) {
			if (!task.isCompleted()) {
				System.out.println("Task is already incomplete.");
			} else {
				task.markIncomplete();
				System.out.println("Task marked as incomplete!");
			}
		} else {
			System.out.println("Task with ID " + id + " not found.");
		}
	}

	public void updateTask(int id, String newTitle, String newDescription, Task.Priority newPriority) {
		Task task = findTaskById(id);
		if (task != null) {
			task.setTitle(newTitle);
			task.setDescription(newDescription);
			task.setPriority(newPriority);
			System.out.println("Task updated successfully!");
		} else {
			System.out.println("Task with ID " + id + " not found.");
		}
	}

	public void deleteTask(int id) {
		Task task = findTaskById(id);
		if (task != null) {
			tasks.remove(task);
			System.out.println("Task deleted successfully!");
		} else {
			System.out.println("Task with ID " + id + " not found.");
		}
	}

	public void searchTasks(String keyword) {
		List<Task> matchingTasks = tasks.stream()
				.filter(task -> task.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
						task.getDescription().toLowerCase().contains(keyword.toLowerCase()))
				.toList();

		if (matchingTasks.isEmpty()) {
			System.out.println("No tasks found matching: " + keyword);
			return;
		}

		System.out.println("\n=== SEARCH RESULTS FOR: " + keyword + " ===");
		for (Task task : matchingTasks) {
			System.out.println(task);
			System.out.println();
		}
	}

	public void getStatistics() {
		int total = tasks.size();
		int completed = (int) tasks.stream().filter(Task::isCompleted).count();
		int pending = total - completed;

		Map<Task.Priority, Long> priorityCount = new HashMap<>();
		for (Task.Priority priority : Task.Priority.values()) {
			priorityCount.put(priority, tasks.stream()
					.filter(task -> !task.isCompleted() && task.getPriority() == priority)
					.count());
		}

		System.out.println("\n=== TASK STATISTICS ===");
		System.out.println("Total tasks: " + total);
		System.out.println("Completed: " + completed);
		System.out.println("Pending: " + pending);
		if (total > 0) {
			System.out.println("Completion rate: " + String.format("%.1f%%", (completed * 100.0 / total)));
		}

		System.out.println("\nPending tasks by priority:");
		for (Task.Priority priority : Task.Priority.values()) {
			System.out.println("  " + priority.getLabel() + ": " + priorityCount.get(priority));
		}
	}

	private Task findTaskById(int id) {
		return tasks.stream()
				.filter(task -> task.getId() == id)
				.findFirst()
				.orElse(null);
	}
}