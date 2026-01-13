package org.example;

/**
 * Represents a node in an AVL tree.
 * An AVL tree is a self-balancing binary search tree where
 * the height difference (balance factor) of left and right subtrees
 * is at most 1.
 *
 * @param <T> The type of the value stored in the node. This type must
 *            be comparable for proper AVL tree functionality.
 */
public class AVLNode<T> {
    /**
     * The value stored in the node.
     */
    T value;

    /**
     * Reference to the left child of the node.
     */
    AVLNode<T> left;

    /**
     * Reference to the right child of the node.
     */
    AVLNode<T> right;

    /**
     * The height of the node. The height is the number of edges
     * on the longest path from the node to a leaf.
     */
    int height;

    /**
     * Constructor to initialize an AVL node with a given value.
     * The left and right children are initialized to {@code null},
     * and the height is set to 0.
     *
     * @param value The value to be stored in the node.
     */
    public AVLNode(T value) {
        this.value = value;
        this.left = this.right = null;
        this.height = 0;
    }

    /**
     * Retrieves the value stored in the node.
     *
     * @return The value of the node.
     */
    public T getValue() {
        return value;
    }

    /**
     * Retrieves the height of the node.
     *
     * @return The height of the node.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Retrieves the left child of the node.
     *
     * @return The left child of the node, or {@code null} if no child exists.
     */
    public AVLNode<T> getLeft() {
        return left;
    }

    /**
     * Retrieves the right child of the node.
     *
     * @return The right child of the node, or {@code null} if no child exists.
     */
    public AVLNode<T> getRight() {
        return right;
    }

    /**
     * Sets the left child of the node.
     *
     * @param left The node to be set as the left child.
     */
    public void setLeft(AVLNode<T> left) {
        this.left = left;
    }

    /**
     * Sets the right child of the node.
     *
     * @param right The node to be set as the right child.
     */
    public void setRight(AVLNode<T> right) {
        this.right = right;
    }

    /**
     * Sets the height of the node.
     *
     * @param height The height to be assigned to the node.
     */
    public void setHeight(int height) {
        this.height = height;
    }
}
