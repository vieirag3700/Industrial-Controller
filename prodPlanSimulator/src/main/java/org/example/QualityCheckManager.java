package org.example;

import java.util.*;

/**
 * The QualityCheckManager class is responsible for managing quality checks in a production environment.
 * It generates quality checks from a production tree, keeps track of their completion status, and provides
 * methods for retrieving and completing quality checks.
 */
public class QualityCheckManager {
    private final PriorityQueue<QualityCheck> priorityQueue;
    private final Map<Integer, QualityCheck> qualityChecksById;

    /**
     * Constructs a new QualityCheckManager.
     */
    public QualityCheckManager() {
        this.priorityQueue = new PriorityQueue<>(Comparator.comparingInt(QualityCheck::getDepth));
        this.qualityChecksById = new HashMap<>();
    }

    /**
     * Generates quality checks from the given production tree.
     * For each operation node in the tree, a quality check is created and added to the priority queue.
     *
     * @param productionTree the production tree from which to generate quality checks
     */
    public void generateQualityChecks(ProductionTree productionTree) {
        if (productionTree.getRoot() == null) return;

        // Use a queue to traverse the tree level by level
        Queue<ProductionTreeNode> queue = new LinkedList<>();
        queue.offer(productionTree.getRoot());

        while (!queue.isEmpty()) {
            ProductionTreeNode node = queue.poll();

            if (node.isOperation()) {
                // Create a quality check for each operation
                QualityCheck check = new QualityCheck(
                        node.getId(),
                        node.getName(),
                        node.getDepth(),
                        generateQualityCheckDescription(node)
                );


                priorityQueue.offer(check);
                qualityChecksById.put(check.getId(), check);
            }

            // Add children to queue

            queue.addAll(node.getChildren());
        }
    }

    private String generateQualityCheckDescription(ProductionTreeNode node) {
        return String.format("Perform quality inspection for operation '%s'. Check all inputs and outputs meet specifications.",
                node.getName());

    }

    /**
     * Retrieves the next highest priority quality check.
     *
     * @return the next highest priority quality check, or null if there are no pending checks
     */
    public QualityCheck getNextCheck() {
        return priorityQueue.peek();
    }

    /**
     * Completes a quality check by its ID.
     * Marks the quality check as completed and removes it from the priority queue.
     *
     * @param checkId the ID of the quality check to complete
     * @return true if the quality check was successfully completed, false otherwise
     */
    public boolean completeCheck(int checkId) {
        QualityCheck check = qualityChecksById.get(checkId);
        if (check != null && !check.isCompleted()) {
            check.setCompleted(true);
            priorityQueue.remove(check);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all pending quality checks in priority order (by depth).
     *
     * @return a list of pending quality checks, ordered by depth
     */
    public List<QualityCheck> getPendingChecks() {
        List<QualityCheck> pendingChecks = new ArrayList<>(priorityQueue);
        pendingChecks.sort(Comparator.comparingInt(QualityCheck::getDepth)); // Ensure order by depth
        return pendingChecks;
    }

    /**
     * Returns the count of remaining quality checks.
     *
     * @return the count of remaining quality checks
     */
    public int getRemainingCheckCount() {
        return priorityQueue.size();
    }
}
