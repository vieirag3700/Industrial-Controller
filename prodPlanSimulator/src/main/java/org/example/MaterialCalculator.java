package org.example;

import java.util.HashMap;
import java.util.Map;

/**
 * The MaterialCalculator class is responsible for calculating the total materials
 * and their quantities in a production tree.
 */
public class MaterialCalculator {
    private final ProductionTree productionTree;

    /**
     * Constructs a MaterialCalculator with the specified production tree.
     *
     * @param productionTree the production tree to calculate materials from
     */
    public MaterialCalculator(ProductionTree productionTree) {
        this.productionTree = productionTree;
    }

    /**
     * Calculates the total quantities of all materials in the production tree.
     *
     * @return a map where the keys are material names and the values are their total quantities
     */
    public Map<String, Double> calculateTotalMaterials() {
        Map<String, Double> materialTotals = new HashMap<>();
        calculateTotalMaterials(productionTree.getRoot(), materialTotals);
        return materialTotals;
    }

    /**
     * Calculates the total sum of all material quantities in the production tree.
     *
     * @return the total sum of all material quantities
     */
    public double calculateTotalSum() {
        Map<String, Double> materialTotals = calculateTotalMaterials();
        double totalSum = 0.0;
        for (double value : materialTotals.values()) {
            totalSum += value;
        }
        return totalSum;
    }

    /**
     * Recursively calculates the total quantities of materials in the production tree.
     *
     * @param node the current node in the production tree
     * @param materialTotals a map to store the total quantities of materials
     */
    private void calculateTotalMaterials(ProductionTreeNode node, Map<String, Double> materialTotals) {
        if (node == null) return;

        if (!node.isOperation()) {
            materialTotals.put(node.getName(), materialTotals.getOrDefault(node.getName(), 0.0) + node.getValue());
        }

        for (ProductionTreeNode child : node.getChildren()) {
            calculateTotalMaterials(child, materialTotals);
        }
    }
}