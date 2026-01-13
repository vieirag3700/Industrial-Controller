package test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import org.example.*;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    private ItemOld highPriorityItem;
    private ItemOld normalPriorityItem;
    private ItemOld lowPriorityItem;
    private Task highPriorityTask;
    private Task normalPriorityTask;
    private Task lowPriorityTask;

    @BeforeEach
    void setUp() {
        // Define operations for each item
        List<String> operations = Arrays.asList("Cut", "Drill", "Paint");

        // Creating items with different IDs, priorities, and the same operations
        highPriorityItem = new ItemOld("Item1", ItemOld.Priority.HIGH, operations);
        normalPriorityItem = new ItemOld("Item2", ItemOld.Priority.NORMAL, operations);
        lowPriorityItem = new ItemOld("Item3", ItemOld.Priority.LOW, operations);

        // Creating tasks with different items and specific operations
        highPriorityTask = new Task(highPriorityItem, "Cut");
        normalPriorityTask = new Task(normalPriorityItem, "Drill");
        lowPriorityTask = new Task(lowPriorityItem, "Paint");
    }

    @Test
    void testGetItem() {
        assertEquals(highPriorityItem, highPriorityTask.getItem(), "The item should be correctly associated with the task.");
        assertEquals(normalPriorityItem, normalPriorityTask.getItem(), "The item should be correctly associated with the task.");
        assertEquals(lowPriorityItem, lowPriorityTask.getItem(), "The item should be correctly associated with the task.");
    }

    @Test
    void testGetOperation() {
        assertEquals("Cut", highPriorityTask.getOperation(), "The operation should match the one provided in the constructor.");
        assertEquals("Drill", normalPriorityTask.getOperation(), "The operation should match the one provided in the constructor.");
        assertEquals("Paint", lowPriorityTask.getOperation(), "The operation should match the one provided in the constructor.");
    }

    @Test
    void testGetPriority() {
        assertEquals(3, highPriorityTask.getPriority(), "The priority for a HIGH priority item should be 3.");
        assertEquals(2, normalPriorityTask.getPriority(), "The priority for a NORMAL priority item should be 2.");
        assertEquals(1, lowPriorityTask.getPriority(), "The priority for a LOW priority item should be 1.");
    }

    @Test
    void testToString() {
        String highPriorityString = "Task{item=" + highPriorityItem + ", operation='Cut', priority=3}";
        String normalPriorityString = "Task{item=" + normalPriorityItem + ", operation='Drill', priority=2}";
        String lowPriorityString = "Task{item=" + lowPriorityItem + ", operation='Paint', priority=1}";

        assertEquals(highPriorityString, highPriorityTask.toString(), "toString should match the expected format for HIGH priority.");
        assertEquals(normalPriorityString, normalPriorityTask.toString(), "toString should match the expected format for NORMAL priority.");
        assertEquals(lowPriorityString, lowPriorityTask.toString(), "toString should match the expected format for LOW priority.");
    }
}
