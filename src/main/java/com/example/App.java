package com.example;

import java.util.ArrayList;
import java.util.List;

public class App {
    private List<String> tasks = new ArrayList<String>();

    public App() {
    }

    public void addTask(String task) {
        if (task != null && !task.trim().isEmpty()) {
            tasks.add(task);
        }
    }

    public List<String> getTasks() {
        return tasks;
    }

    public boolean updateTask(int index, String newTask) {
        if (index >= 0 && index < tasks.size() && newTask != null && !newTask.trim().isEmpty()) {
            tasks.set(index, newTask);
            return true;
        }
        return false;
    }

    public boolean deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("To-Do List Management System Microservice started!");
    }
}