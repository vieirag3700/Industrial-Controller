package org.example;

import java.util.ArrayList;
import java.util.List;

public class ProductionTreeNode implements Comparable<ProductionTreeNode>{
    private String name; // Name of the operation or item
    private double value; // Value (e.g., quantity, time, or cost)
    private boolean isOperation; // True for operations, false for items
    private final List<ProductionTreeNode> children; // List of child nodes
    private int id;
    private int depth;
    public ProductionTreeNode(int id, String name, double value, boolean isOperation) {
        this.id = id;
        this.name = name;
        this.value = value;
        this.isOperation = isOperation;
        this.children = new ArrayList<>();
        this.depth = -1;
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public boolean isOperation() {
        return isOperation;
    }

    public List<ProductionTreeNode> getChildren() {
        return children;
    }

    public void addChild(ProductionTreeNode child) {
        this.children.add(child);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getDepth() {
        return depth;
    }

    public void setDepth(int depth) {
        this.depth = depth;
    }
    public int compareTo(ProductionTreeNode other) {
        return Double.compare(this.value, other.value);
    }
    @Override
    public String toString() {
        return String.format("Node(ID: %d, Name: %s, Depth: %d, IsOperation: %b)", id, name, depth, isOperation);
    }
}