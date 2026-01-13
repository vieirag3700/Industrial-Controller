package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an AVL Tree, a self-balancing binary search tree.
 * Ensures that for every node, the height difference (balance factor)
 * of the left and right subtrees is at most 1 after every insertion.
 *
 * @param <T> The type of elements stored in the tree. This type must
 *            implement the {@code Comparable} interface for proper ordering.
 */
public class AVLTree<T extends Comparable<T>> {
    /**
     * The root node of the AVL tree.
     */
    private AVLNode<T> root;

    /**
     * Inserts a value into the AVL tree while maintaining balance.
     *
     * @param value The value to insert into the tree.
     */
    public void insert(T value) {
        root = insert(root, value);
    }

    /**
     * Retrieves the root node of the AVL tree.
     *
     * @return The root node of the tree.
     */
    public AVLNode<T> getRoot() {
        return root;
    }

    /**
     * Performs an in-order traversal of the AVL tree.
     * Returns a list of values in ascending order.
     *
     * @return A {@code List} containing the values in the tree in sorted order.
     */
    public List<T> inOrderTraversal() {
        List<T> result = new ArrayList<>();
        inOrderTraversal(root, result);
        return result;
    }

    /**
     * Helper method for recursive in-order traversal.
     *
     * @param node   The current node being traversed.
     * @param result The list to which values are added in sorted order.
     */
    private void inOrderTraversal(AVLNode<T> node, List<T> result) {
        if (node != null) {
            inOrderTraversal(node.left, result);
            result.add(node.value);
            inOrderTraversal(node.right, result);
        }
    }

    /**
     * Helper method to insert a value into the subtree rooted at a given node.
     * Balances the tree after insertion if necessary.
     *
     * @param node  The current root of the subtree.
     * @param value The value to insert.
     * @return The new root of the subtree after insertion.
     */
    private AVLNode<T> insert(AVLNode<T> node, T value) {
        if (node == null) {
            return new AVLNode<>(value);
        }

        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = insert(node.left, value);
        } else if (cmp > 0) {
            node.right = insert(node.right, value);
        } else {
            return node; // Duplicate values are not allowed
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));
        return balance(node);
    }

    /**
     * Balances the subtree rooted at a given node by performing rotations.
     *
     * @param node The current root of the subtree.
     * @return The new root of the balanced subtree.
     */
    private AVLNode<T> balance(AVLNode<T> node) {
        int balanceFactor = height(node.left) - height(node.right);

        if (balanceFactor > 1) {
            if (height(node.left.left) >= height(node.left.right)) {
                node = rotateRight(node);
            } else {
                node = rotateLeftRight(node);
            }
        } else if (balanceFactor < -1) {
            if (height(node.right.right) >= height(node.right.left)) {
                node = rotateLeft(node);
            } else {
                node = rotateRightLeft(node);
            }
        }

        return node;
    }

    /**
     * Performs a left rotation on the subtree rooted at a given node.
     *
     * @param node The root of the subtree to rotate.
     * @return The new root of the rotated subtree.
     */
    private AVLNode<T> rotateLeft(AVLNode<T> node) {
        AVLNode<T> newRoot = node.right;
        node.right = newRoot.left;
        newRoot.left = node;
        node.height = 1 + Math.max(height(node.left), height(node.right));
        newRoot.height = 1 + Math.max(height(newRoot.left), height(newRoot.right));
        return newRoot;
    }

    /**
     * Performs a right rotation on the subtree rooted at a given node.
     *
     * @param node The root of the subtree to rotate.
     * @return The new root of the rotated subtree.
     */
    private AVLNode<T> rotateRight(AVLNode<T> node) {
        AVLNode<T> newRoot = node.left;
        node.left = newRoot.right;
        newRoot.right = node;
        node.height = 1 + Math.max(height(node.left), height(node.right));
        newRoot.height = 1 + Math.max(height(newRoot.left), height(newRoot.right));
        return newRoot;
    }

    /**
     * Performs a left-right rotation on the subtree rooted at a given node.
     *
     * @param node The root of the subtree to rotate.
     * @return The new root of the rotated subtree.
     */
    private AVLNode<T> rotateLeftRight(AVLNode<T> node) {
        node.left = rotateLeft(node.left);
        return rotateRight(node);
    }

    /**
     * Performs a right-left rotation on the subtree rooted at a given node.
     *
     * @param node The root of the subtree to rotate.
     * @return The new root of the rotated subtree.
     */
    private AVLNode<T> rotateRightLeft(AVLNode<T> node) {
        node.right = rotateRight(node.right);
        return rotateLeft(node);
    }

    /**
     * Retrieves the height of a node in the AVL tree.
     *
     * @param node The node whose height is to be determined.
     * @return The height of the node, or -1 if the node is null.
     */
    private int height(AVLNode<T> node) {
        return node == null ? -1 : node.height;
    }
}
