package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The MaterialQuantityTracker class manages a collection of materials and their quantities.
 * It allows for adding materials, retrieving them in order, and building the tracker from a ProductionTree.
 */
public class MaterialQuantityTracker {
    private MaterialNode root;

    /**
     * Constructs an empty MaterialQuantityTracker.
     */
    public MaterialQuantityTracker() {
        this.root = null;
    }

    /**
     * Adds a material with the specified quantity to the tracker.
     *
     * @param material the name of the material
     * @param quantity the quantity of the material
     */
    public void addMaterial(String material, double quantity) {
        root = addMaterialRecursive(root, material, quantity);
    }

    private MaterialNode addMaterialRecursive(MaterialNode current, String material, double quantity) {
        if (current == null) {
            return new MaterialNode(quantity, material);
        }

        if (Math.abs(current.getQuantity() - quantity) < 0.0001) {
            // If quantities are equal (considering floating-point precision)
            current.addMaterial(material);
            return current;
        }

        if (quantity < current.getQuantity()) {
            current.setLeft(addMaterialRecursive(current.getLeft(), material, quantity));
        } else {
            current.setRight(addMaterialRecursive(current.getRight(), material, quantity));
        }

        return current;
    }

    /**
     * Returns a list of MaterialQuantityEntry objects representing the materials and their quantities in order.
     * The order can be either ascending or descending.
     *
     * @param ascending if true, the list is in ascending order; if false, in descending order
     * @return a list of MaterialQuantityEntry objects
     */
    public List<MaterialQuantityEntry> getMaterialsInOrder(boolean ascending) {
        List<MaterialQuantityEntry> result = new ArrayList<>();
        collectMaterialsInOrder(root, result);

        if (!ascending) {
            Collections.reverse(result);
        }

        return result;
    }

    private void collectMaterialsInOrder(MaterialNode node, List<MaterialQuantityEntry> result) {
        if (node == null) {
            return;
        }

        // In-order traversal
        collectMaterialsInOrder(node.getLeft(), result);
        result.add(new MaterialQuantityEntry(node.getQuantity(), node.getMaterials()));
        collectMaterialsInOrder(node.getRight(), result);
    }

    /**
     * Builds a MaterialQuantityTracker from a given ProductionTree.
     *
     * @param productionTree the ProductionTree to build the tracker from
     * @return a MaterialQuantityTracker built from the ProductionTree
     */
    public static MaterialQuantityTracker buildFromProductionTree(ProductionTree productionTree) {
        MaterialQuantityTracker tracker = new MaterialQuantityTracker();
        buildFromNode(productionTree.getRoot(), tracker);
        return tracker;
    }

    private static void buildFromNode(ProductionTreeNode node, MaterialQuantityTracker tracker) {
        if (node == null) {
            return;
        }

        // Add non-operation nodes (materials) to the tracker
        if (!node.isOperation()) {
            tracker.addMaterial(node.getName(), node.getValue());
        }

        // Recursively process children
        for (ProductionTreeNode child : node.getChildren()) {
            buildFromNode(child, tracker);
        }
    }
}
