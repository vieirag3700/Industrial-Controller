package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an entry for material quantities.
 */
public class MaterialQuantityEntry {
    private final double quantity;
    private final List<String> materials;

    /**
     * Constructs a new MaterialQuantityEntry with the specified quantity and list of materials.
     *
     * @param quantity  the quantity of the materials
     * @param materials the list of materials
     */
    public MaterialQuantityEntry(double quantity, List<String> materials) {
        this.quantity = quantity;
        this.materials = new ArrayList<>(materials);
    }

    /**
     * Returns the quantity of the materials.
     *
     * @return the quantity of the materials
     */
    public double getQuantity() {
        return quantity;
    }

    /**
     * Returns the list of materials.
     *
     * @return the list of materials
     */
    public List<String> getMaterials() {
        return materials;
    }

    /**
     * Returns a string representation of the material quantity entry.
     *
     * @return a string representation of the material quantity entry
     */
    @Override
    public String toString() {
        return String.format("Quantity: %.4f - Materials: %s", quantity, String.join(", ", materials));
    }
}
