
package org.example;

// The idea behind creating a Task was to decouple the operation being executed from the Item itself,
// as this could make it easier to manage the queue of operations with different priorities.
// Each operation on an Item becomes its own "task" in the simulation queue.
/**
 * Represents a task in the production simulation, which decouples the operation
 * being executed from the Item. This allows each operation on an Item to be
 * managed as an individual "task" in a simulation queue, providing flexibility
 * in handling tasks with varying priorities.
 */
public class Task {

    private final ItemOld item;
    private final String operation;
    private final int priority;
    /**
     * Constructs a Task associated with a specific Item and operation.
     * The priority is automatically determined based on the priority level of the Item:
     * <ul>
     *     <li>HIGH priority: 3</li>
     *     <li>NORMAL priority: 2</li>
     *     <li>LOW priority: 1</li>
     * </ul>
     *
     * @param item      The Item associated with this task.
     * @param operation The operation to be performed on the Item.
     */
    // Constructor: Initialize a task with the item, operation, and priority level
    public Task(ItemOld item, String operation) {
        this.item = item;
        this.operation = operation;
        this.priority = item.getPriority() == ItemOld.Priority.HIGH ? 3 :
                item.getPriority() == ItemOld.Priority.NORMAL ? 2 : 1;
    }

    // Getters for accessing task details
    /**
     * Gets the Item associated with this task.
     *
     * @return The Item on which this task is to be performed.
     */
    public ItemOld getItem() {
        return item;
    }
    /**
     * Gets the operation to be executed as part of this task.
     *
     * @return The operation name.
     */
    public String getOperation() {
        return operation;
    }
    /**
     * Gets the priority of this task.
     * Priority values range from 1 (LOW) to 3 (HIGH).
     *
     * @return The priority level of the task.
     */
    public int getPriority() {
        return priority;
    }
    /**
     * Returns a string representation of the task, including the associated Item,
     * the operation to be performed, and the priority level.
     *
     * @return A string describing the task.
     */
    @Override
    public String toString() {
        return "Task{" +
                "item=" + item +
                ", operation='" + operation + '\'' +
                ", priority=" + priority +
                '}';
    }
}
