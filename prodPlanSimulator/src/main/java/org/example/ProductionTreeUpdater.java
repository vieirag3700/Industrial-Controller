package org.example;

/**
 * The ProductionTreeUpdater class is responsible for updating the quantities of nodes
 * in a production tree.
 */
public class ProductionTreeUpdater {

    private final ProductionTree productionTree;

    /**
     * Constructs a ProductionTreeUpdater with the specified production tree.
     *
     * @param productionTree the production tree to update
     */
    public ProductionTreeUpdater(ProductionTree productionTree) {
        this.productionTree = productionTree;
    }

    /**
     * Updates the quantity of a node with the specified ID in the production tree.
     *
     * @param opId the ID of the node to update
     * @param quantity the new quantity to set
     * @return true if the quantity was successfully updated, false otherwise
     */
    public boolean updateQuantity(int opId, double quantity) {
        return updateQuantity(productionTree.getRoot(), opId, quantity);
    }

    /**
     * Recursively updates the quantity of a node with the specified ID in the production tree.
     *
     * @param root the current node in the production tree
     * @param opId the ID of the node to update
     * @param quantity the new quantity to set
     * @return true if the quantity was successfully updated, false otherwise
     */
    private boolean updateQuantity(ProductionTreeNode root, int opId, double quantity) {
        if (root == null) {
            return false;
        }

        if (root.getId() == opId) {
            root.setValue(quantity);
            return true;
        }

        for (ProductionTreeNode child : root.getChildren()) {
            if (updateQuantity(child, opId, quantity)) {
                return true;
            }
        }

        return false;
    }
}