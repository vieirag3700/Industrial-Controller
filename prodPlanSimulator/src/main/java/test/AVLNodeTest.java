package test;

import org.example.AVLNode;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AVLNodeTest {

    @Test
    void testConstructorAndInitialValues() {
        AVLNode<Integer> node = new AVLNode<>(10);

        // Check the initialized value
        assertEquals(10, node.getValue());

        // Check that left and right children are null
        assertNull(node.getLeft());
        assertNull(node.getRight());

        // Check that the height is initialized to 0
        assertEquals(0, node.getHeight());
    }

    @Test
    void testSetLeftChild() {
        AVLNode<Integer> parent = new AVLNode<>(10);
        AVLNode<Integer> leftChild = new AVLNode<>(5);

        // Set left child using setter
        parent.setLeft(leftChild);

        // Verify the left child
        assertEquals(leftChild, parent.getLeft());
        assertEquals(5, parent.getLeft().getValue());
    }

    @Test
    void testSetRightChild() {
        AVLNode<Integer> parent = new AVLNode<>(10);
        AVLNode<Integer> rightChild = new AVLNode<>(15);

        // Set right child using setter
        parent.setRight(rightChild);

        // Verify the right child
        assertEquals(rightChild, parent.getRight());
        assertEquals(15, parent.getRight().getValue());
    }

    @Test
    void testSetHeight() {
        AVLNode<Integer> node = new AVLNode<>(10);

        // Set height using setter
        node.setHeight(2);

        // Verify the height
        assertEquals(2, node.getHeight());
    }
}
