package com.akash.todo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Task class to represent individual todo items
public class Task {
	private static int nextId = 1;
	private int id;
	private String title;
	private String description;
	private Priority priority;
	private boolean completed;
	private LocalDateTime createdAt;
	private LocalDateTime completedAt;

	public enum Priority {
		LOW(1, "Low"),
		MEDIUM(2, "Medium"), 
		HIGH(3, "High");

		private final int value;
		private final String label;

		Priority(int value, String label) {
			this.value = value;
			this.label = label;
		}

		public int getValue() { return value; }
		public String getLabel() { return label; }
	}

	public Task(String title, String description, Priority priority) {
		this.id = nextId++;
		this.title = title;
		this.description = description;
		this.priority = priority;
		this.completed = false;
		this.createdAt = LocalDateTime.now();
	}

	// Getters
	public int getId() { return id; }
	public String getTitle() { return title; }
	public String getDescription() { return description; }
	public Priority getPriority() { return priority; }
	public boolean isCompleted() { return completed; }
	public LocalDateTime getCreatedAt() { return createdAt; }
	public LocalDateTime getCompletedAt() { return completedAt; }

	// Setters
	public void setTitle(String title) { this.title = title; }
	public void setDescription(String description) { this.description = description; }
	public void setPriority(Priority priority) { this.priority = priority; }

	public void markCompleted() {
		this.completed = true;
		this.completedAt = LocalDateTime.now();
	}

	public void markIncomplete() {
		this.completed = false;
		this.completedAt = null;
	}

	@Override
	public String toString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		String status = completed ? "✓" : "○";
		String completedInfo = completed ? " (Completed: " + completedAt.format(formatter) + ")" : "";

		return String.format("[%s] %d. %s (%s)%s\n    %s\n    Created: %s",
				status, id, title, priority.getLabel(), completedInfo, description, createdAt.format(formatter));
	}
}







