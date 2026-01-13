package org.example;

import java.util.*;

public class MaterialNode {
    private double quantity;
    private List<String> materials;
    private MaterialNode left;
    private MaterialNode right;

    public MaterialNode(double quantity, String material) {
        this.quantity = quantity;
        this.materials = new ArrayList<>();
        this.materials.add(material);
        this.left = null;
        this.right = null;
    }

    public double getQuantity() {
        return quantity;
    }

    public List<String> getMaterials() {
        return materials;
    }

    public MaterialNode getLeft() {
        return left;
    }

    public MaterialNode getRight() {
        return right;
    }

    public void setLeft(MaterialNode left) {
        this.left = left;
    }

    public void setRight(MaterialNode right) {
        this.right = right;
    }

    public void addMaterial(String material) {
        if (!materials.contains(material)) {
            materials.add(material);
        }
    }
}

