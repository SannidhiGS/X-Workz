// File: TaskRunner.java
package com.xworkz.task;

import com.xworkz.task.impl.TodoistImpl;

public class TaskRunner {
    public static void main(String[] args) {
        TaskManager manager = new TodoistImpl();
        manager.addTask();
        manager.completeTask();
        manager.deleteTask();
    }
}
