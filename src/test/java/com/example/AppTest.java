package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class AppTest {
    
    private App app;

    @BeforeEach
    public void setUp() {
        app = new App();
    }

    @Test
    public void testAddTask() {
        app.addTask("Learn JUnit 5");
        List<String> tasks = app.getTasks();
        assertEquals(1, tasks.size());
        assertEquals("Learn JUnit 5", tasks.get(0));
    }

    @Test
    public void testUpdateTask() {
        app.addTask("To be updated");
        boolean updated = app.updateTask(0, "Updated Task");
        assertTrue(updated);
        assertEquals("Updated Task", app.getTasks().get(0));
    }

    @Test
    public void testUpdateTaskInvalidIndex() {
        app.addTask("Task 1");
        boolean updated = app.updateTask(5, "Invalid Update");
        assertFalse(updated);
    }

    @Test
    public void testDeleteTask() {
        app.addTask("Task to delete");
        boolean deleted = app.deleteTask(0);
        assertTrue(deleted);
        assertEquals(0, app.getTasks().size());
    }

    @Test
    public void testDeleteTaskInvalidIndex() {
        app.addTask("Task 1");
        boolean deleted = app.deleteTask(5);
        assertFalse(deleted);
        assertEquals(1, app.getTasks().size());
    }
}
