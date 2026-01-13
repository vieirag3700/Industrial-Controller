package org.example;

/**
 * The QualityCheck class represents a quality check process in a production environment.
 * It includes information about the ID, operation name, depth, description, and completion status of the quality check.
 * This class implements the Comparable interface to allow for sorting based on depth, where a higher depth indicates a higher priority.
 */
public class QualityCheck implements Comparable<QualityCheck> {
    private final int id;
    private final String operationName;
    private final int depth;
    private final String description;
    private boolean completed;

    /**
     * Constructs a new QualityCheck instance.
     *
     * @param id            the ID of the quality check
     * @param operationName the name of the operation associated with the quality check
     * @param depth         the depth of the quality check in the production process
     * @param description   a description of the quality check
     */
    public QualityCheck(int id, String operationName, int depth, String description) {
        this.id = id;
        this.operationName = operationName;
        this.depth = depth;
        this.description = description;
        this.completed = false;
    }

    /**
     * Compares this quality check with another based on depth.
     * A higher depth indicates closer proximity to the final product and thus higher priority.
     *
     * @param other the other QualityCheck to compare against
     * @return a negative integer, zero, or a positive integer as this quality check is less than,
     * equal to, or greater than the specified quality check
     */
    @Override
    public int compareTo(QualityCheck other) {
        return Integer.compare(other.depth, this.depth);
    }

    /**
     * Returns the ID of the quality check.
     *
     * @return the ID of the quality check
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the name of the operation associated with the quality check.
     *
     * @return the name of the operation
     */
    public String getOperationName() {
        return operationName;
    }

    /**
     * Returns the depth of the quality check in the production process.
     *
     * @return the depth of the quality check
     */
    public int getDepth() {
        return depth;
    }

    /**
     * Returns the description of the quality check.
     *
     * @return the description of the quality check
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns whether the quality check is completed.
     *
     * @return true if the quality check is completed, false otherwise
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Sets the completion status of the quality check.
     *
     * @param completed the new completion status
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    /**
     * Returns a string representation of the quality check.
     *
     * @return a string representation of the quality check
     */
    @Override
    public String toString() {
        return String.format("Quality Check [ID: %d, Operation: %s, Depth: %d, Status: %s]\n  Description: %s",
                id, operationName, depth, completed ? "Completed" : "Pending", description);
    }
}
