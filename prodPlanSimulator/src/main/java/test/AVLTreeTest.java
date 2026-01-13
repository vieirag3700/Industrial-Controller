package test;

import org.example.AVLTree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class AVLTreeTest {

    @Test
    void testInsertSingleRotationLeft() {
        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        assertEquals(List.of(10, 20, 30), tree.inOrderTraversal());
        assertEquals(20, tree.getRoot().getValue());
    }

    @Test
    void testInsertSingleRotationRight() {
        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(30);
        tree.insert(20);
        tree.insert(10);
        assertEquals(List.of(10, 20, 30), tree.inOrderTraversal());
        assertEquals(20, tree.getRoot().getValue());
    }

    @Test
    void testInsertDoubleRotationLeftRight() {
        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(30);
        tree.insert(10);
        tree.insert(20);
        assertEquals(List.of(10, 20, 30), tree.inOrderTraversal());
        assertEquals(20, tree.getRoot().getValue());
    }

    @Test
    void testInsertDoubleRotationRightLeft() {
        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(10);
        tree.insert(30);
        tree.insert(20);
        assertEquals(List.of(10, 20, 30), tree.inOrderTraversal());
        assertEquals(20, tree.getRoot().getValue());
    }

    @Test
    void testInsertDuplicates() {
        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(10);
        tree.insert(10);
        assertEquals(List.of(10), tree.inOrderTraversal());
    }

    @Test
    void testInOrderTraversal() {
        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(3);
        tree.insert(1);
        tree.insert(4);
        tree.insert(2);
        assertEquals(List.of(1, 2, 3, 4), tree.inOrderTraversal());
    }

    @Test
    void testEmptyTreeTraversal() {
        AVLTree<Integer> tree = new AVLTree<>();
        assertTrue(tree.inOrderTraversal().isEmpty());
    }

    @Test
    void testHeightCalculation() {
        AVLTree<Integer> tree = new AVLTree<>();
        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        assertEquals(1, tree.getRoot().getHeight());
        assertEquals(0, tree.getRoot().getLeft().getHeight());
        assertEquals(0, tree.getRoot().getRight().getHeight());
    }
}

