// File: TodoistImpl.java
package com.xworkz.task.impl;

import com.xworkz.task.TaskManager;

public class TodoistImpl implements TaskManager {

    @Override
    public void addTask() {
        System.out.println("Adding a new task in Todoist...");
    }

    @Override
    public void completeTask() {
        System.out.println("Marking task as completed in Todoist...");
    }

    @Override
    public void deleteTask() {
        System.out.println("Deleting a task from Todoist...");
    }
}
