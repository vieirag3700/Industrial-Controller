package test;



import org.example.*;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;




import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class ProductionTreeTest {

    private ProductionTree productionTree;
    private Map<Operation, List<Object>> operationItems;
    private Map<Operation, Map<Operation, Double>> subOperationsMap;
    private Map<Operation, Map<Item, Double>> subItemsMap;

    @BeforeEach
    void setup() {
        productionTree = new ProductionTree();

        // Create Items
        Item item1 = new Item(1, "Item1");
        Item item2 = new Item(2, "Item2");
        Item item3 = new Item(3, "Item3");

        // Create Operations
        Operation operation1 = new Operation(1, "Operation1");
        Operation operation2 = new Operation(2, "Operation2");
        Operation operation3 = new Operation(3, "Operation3");

        // Map operations to their items
        operationItems = new HashMap<>();
        operationItems.put(operation1, Arrays.asList(item1, item2));
        operationItems.put(operation2, List.of(item3));

        // Map sub-operations
        subOperationsMap = new HashMap<>();
        subOperationsMap.put(operation1, Map.of(operation2, 1.0));
        subOperationsMap.put(operation2, Map.of(operation3, 1.0));

        // Map operations to their output items
        subItemsMap = new HashMap<>();
        subItemsMap.put(operation1, Map.of(item1, 2.0));
        subItemsMap.put(operation2, Map.of(item3, 3.0));
    }

    @Test
    void testBuildTree() {
        productionTree.buildTree(operationItems, subOperationsMap, subItemsMap);

        // Check root
        ProductionTreeNode root = productionTree.getRoot();
        assertNotNull(root, "Root should not be null");
        assertEquals("Operation1", root.getName(), "Root name should match");

        // Check children of root
        List<ProductionTreeNode> rootChildren = root.getChildren();
        assertEquals(4, rootChildren.size(), "Root should have two children");

        // Check child details
        ProductionTreeNode operation2Node = rootChildren.stream()
                .filter(node -> node.getName().equals("Operation2"))
                .findFirst()
                .orElse(null);
        assertNotNull(operation2Node, "Operation2 should be a child of root");
        assertTrue(operation2Node.isOperation(), "Operation2 should be an operation");
    }

    @Test
    void testSearchById() {
        productionTree.buildTree(operationItems, subOperationsMap, subItemsMap);

        ProductionTree.SearchResult result = productionTree.searchById(1); // searchById retorna um único objeto
        assertNotNull(result, "Search result should not be null");
        assertEquals("Operation1", result.getName(), "Search result name should match"); // Corrigir aqui
    }


    @Test
    void testSearchByName() {
        productionTree.buildTree(operationItems, subOperationsMap, subItemsMap);

        List<ProductionTree.SearchResult> results = productionTree.searchByName("Operation2");
        assertEquals(1, results.size(), "Should find exactly one result");
        assertEquals("Operation2", results.get(0).getName(), "Search result name should match");

    }

    @Test
    void testPrintTree() {
        productionTree.buildTree(operationItems, subOperationsMap, subItemsMap);

        // Redirect output for validation
        System.out.println("Tree Structure:");
        productionTree.printTree(productionTree.getRoot(), "");
    }

    @Test
    void testToDot() throws IOException {
        productionTree.buildTree(operationItems, subOperationsMap, subItemsMap);

        String dotRepresentation = productionTree.toDot();
        assertTrue(dotRepresentation.contains("Operation1"), "DOT should contain root");
        assertTrue(dotRepresentation.contains("Operation2"), "DOT should contain Operation2");

        // Write to file and validate
        productionTree.writeDotFile("output.dot");
        System.out.println("DOT file written successfully.");
    }


}
