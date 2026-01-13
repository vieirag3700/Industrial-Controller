package test;


import org.example.ProductionTreeNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductionTreeNodeTest {

    @Test
    void testConstructorAndGetters() {
        ProductionTreeNode node = new ProductionTreeNode(1, "Operation1", 100.0, true);

        assertEquals(1, node.getId());
        assertEquals("Operation1", node.getName());
        assertEquals(100.0, node.getValue());
        assertTrue(node.isOperation());
        assertNotNull(node.getChildren());
        assertEquals(0, node.getChildren().size());
        assertEquals(-1, node.getDepth());
    }

    @Test
    void testSetters() {
        ProductionTreeNode node = new ProductionTreeNode(1, "Operation1", 100.0, true);

        node.setValue(150.0);
        assertEquals(150.0, node.getValue());

        node.setId(2);
        assertEquals(2, node.getId());

        node.setDepth(3);
        assertEquals(3, node.getDepth());
    }

    @Test
    void testAddChild() {
        ProductionTreeNode parent = new ProductionTreeNode(1, "Parent", 100.0, true);
        ProductionTreeNode child = new ProductionTreeNode(2, "Child", 50.0, false);

        parent.addChild(child);
        List<ProductionTreeNode> children = parent.getChildren();

        assertEquals(1, children.size());
        assertEquals(child, children.get(0));
    }

    @Test
    void testCompareTo() {
        ProductionTreeNode node1 = new ProductionTreeNode(1, "Node1", 100.0, true);
        ProductionTreeNode node2 = new ProductionTreeNode(2, "Node2", 150.0, true);

        assertTrue(node1.compareTo(node2) < 0);
        assertTrue(node2.compareTo(node1) > 0);

        node2.setValue(100.0);
        assertEquals(0, node1.compareTo(node2));
    }

    @Test
    void testToString() {
        ProductionTreeNode node = new ProductionTreeNode(1, "Node1", 100.0, true);
        node.setDepth(2);

        String expected = "Node(ID: 1, Name: Node1, Depth: 2, IsOperation: true)";
        assertEquals(expected, node.toString());
    }

    @Test
    void testComplexTreeStructure() {
        ProductionTreeNode root = new ProductionTreeNode(1, "Root", 200.0, true);
        ProductionTreeNode child1 = new ProductionTreeNode(2, "Child1", 100.0, true);
        ProductionTreeNode child2 = new ProductionTreeNode(3, "Child2", 50.0, false);

        root.addChild(child1);
        root.addChild(child2);

        ProductionTreeNode grandChild = new ProductionTreeNode(4, "GrandChild", 25.0, false);
        child1.addChild(grandChild);

        assertEquals(2, root.getChildren().size());
        assertEquals(1, child1.getChildren().size());
        assertEquals(0, child2.getChildren().size());
        assertEquals(grandChild, child1.getChildren().get(0));
    }
}
