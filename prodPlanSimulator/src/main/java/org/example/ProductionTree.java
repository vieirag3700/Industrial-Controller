package org.example;

import java.io.*;
import java.util.*;
import org.example.ProductionTreeNode;

import guru.nidi.graphviz.attribute.Arrow;
import guru.nidi.graphviz.attribute.Label;
import guru.nidi.graphviz.attribute.Shape;
import guru.nidi.graphviz.engine.Format;
import guru.nidi.graphviz.engine.Graphviz;
import guru.nidi.graphviz.model.MutableGraph;
import guru.nidi.graphviz.model.MutableNode;
import static guru.nidi.graphviz.model.Factory.mutGraph;
import static guru.nidi.graphviz.model.Factory.mutNode;
import static guru.nidi.graphviz.model.Link.to;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

import java.util.*;

public class ProductionTree {
    private ProductionTreeNode root;
    private final Map<Integer, ProductionTreeNode> nodeById = new HashMap<>();
    private final Map<String, List<ProductionTreeNode>> nodesByName = new HashMap<>();

    public void setRoot(ProductionTreeNode root) {
        this.root = root;
    }
    public ProductionTreeNode getRoot() {
        return root;
    }
    public void setRootNode(ProductionTreeNode root) { this.root = root; }
    public void buildTree(Map<Operation, List<Object>> operationItems,
                          Map<Operation, Map<Operation, Double>> subOperationsMap,
                          Map<Operation, Map<Item, Double>> subItemsMap) {
        Map<Operation, ProductionTreeNode> operationNodes = new HashMap<>();
        Set<Operation> visitedOperations = new HashSet<>();
        Map<Operation, Map<Item, Double>> operationItemsMap = new HashMap<>();

        // Convert operationItems (Map<Operation, List<Object>>) into operationItemsMap (Map<Operation, Map<Item, Double>>)
        for (Map.Entry<Operation, List<Object>> entry : operationItems.entrySet()) {
            Operation operation = entry.getKey();
            List<Object> itemList = entry.getValue();

            Map<Item, Double> itemsForOperation = new HashMap<>();
            for (Object obj : itemList) {
                if (obj instanceof Item) { // Ensure the object is an Item
                    Item item = (Item) obj;
                    double quantity = 1.0; // Replace with actual quantity logic if available
                    itemsForOperation.put(item, quantity);
                }
            }

            operationItemsMap.put(operation, itemsForOperation);
        }

        // Create nodes for all operations
        for (Operation operation : operationItems.keySet()) {
            double quantity = operationItems.containsKey(operation) ? 1.0 : 0.0; // Check if operation exists
            ProductionTreeNode node = new ProductionTreeNode(operation.getId(), operation.getName(), quantity, true);
            operationNodes.put(operation, node);
        }

        // Find the root operation
        Operation rootOperation = null;
        for (Operation operation : operationItems.keySet()) {
            if (isRootOperation(operation, subOperationsMap)) {
                rootOperation = operation;
                break;
            }
        }

        if (rootOperation == null) {
            throw new IllegalStateException("No root operation found!");
        }

        // Initialize the root node
        root = operationNodes.get(rootOperation);

        // Attach children recursively starting from the root
        attachChildren(root, rootOperation, subOperationsMap, subItemsMap, operationItemsMap, operationNodes, visitedOperations);

        // Add all nodes to the maps
        for (ProductionTreeNode node : operationNodes.values()) {
            addNodeToMaps(node);
        }
    }

    private boolean isRootOperation(Operation operation, Map<Operation, Map<Operation, Double>> subOperationsMap) {
        for (Map<Operation, Double> subOps : subOperationsMap.values()) {
            if (subOps.containsKey(operation)) {
                return false;
            }
        }
        return true;
    }

    private void attachChildren(ProductionTreeNode parentNode,
                                Operation operation,
                                Map<Operation, Map<Operation, Double>> subOperationsMap,
                                Map<Operation, Map<Item, Double>> subItemsMap,
                                Map<Operation, Map<Item, Double>> operationItemsMap,
                                Map<Operation, ProductionTreeNode> operationNodes,
                                Set<Operation> visitedOperations) {
        // Prevent processing the same operation multiple times
        if (visitedOperations.contains(operation)) {
            return;
        }
        visitedOperations.add(operation);

        // Attach operation-specific items
        Map<Item, Double> operationItems = operationItemsMap.get(operation);
        if (operationItems != null) {
            for (Map.Entry<Item, Double> entry : operationItems.entrySet()) {
                ProductionTreeNode operationItemNode = new ProductionTreeNode(entry.getKey().getId(),
                        entry.getKey().getName(), entry.getValue(), false); // False for items

                // Check for duplicates before adding
                if (!parentNode.getChildren().contains(operationItemNode)) {
                    parentNode.addChild(operationItemNode);
                }
            }
        }

        // Attach sub-operations
        Map<Operation, Double> subOperations = subOperationsMap.get(operation);
        if (subOperations != null) {
            for (Map.Entry<Operation, Double> subEntry : subOperations.entrySet()) {
                ProductionTreeNode subOperationNode = operationNodes.computeIfAbsent(subEntry.getKey(),
                        op -> new ProductionTreeNode(op.getId(), op.getName(), subEntry.getValue(), true)); // True for operations

                // Check for duplicates before adding
                if (!parentNode.getChildren().contains(subOperationNode)) {
                    parentNode.addChild(subOperationNode);
                }

                // Recur for this sub-operation
                attachChildren(subOperationNode, subEntry.getKey(), subOperationsMap, subItemsMap, operationItemsMap, operationNodes, visitedOperations);
            }
        }

        // Attach sub-items (output of the operation)
        Map<Item, Double> subItems = subItemsMap.get(operation);
        if (subItems != null) {
            for (Map.Entry<Item, Double> subEntry : subItems.entrySet()) {
                ProductionTreeNode subItemNode = new ProductionTreeNode(subEntry.getKey().getId(),
                        subEntry.getKey().getName(), subEntry.getValue(), false); // False for items

                // Check for duplicates before adding
                if (!parentNode.getChildren().contains(subItemNode)) {
                    parentNode.addChild(subItemNode);
                }
            }
        }
    }

    private void addNodeToMaps(ProductionTreeNode node) {
        nodeById.put(node.getId(), node);

        // Remover espaços extras ao armazenar nomes
        String trimmedName = node.getName().trim();
        nodesByName.computeIfAbsent(trimmedName, k -> new ArrayList<>()).add(node);
    }


    public SearchResult searchById(int id) {
        ProductionTreeNode node = nodeById.get(id);
        return node != null ? createSearchResult(node) : null;
    }

    public List<SearchResult> searchByName(String name) {
        String trimmedName = name.trim(); // Remover espaços extras na entrada
        List<ProductionTreeNode> nodes = nodesByName.get(trimmedName);
        if (nodes == null) return Collections.emptyList();
        List<SearchResult> results = new ArrayList<>();
        for (ProductionTreeNode node : nodes) {
            results.add(createSearchResult(node));
        }
        return results;
    }


    private SearchResult createSearchResult(ProductionTreeNode node) {
        ProductionTreeNode parent = findParentNode(root, node);
        return new SearchResult(
                node.getId(),
                node.getName(),
                node.isOperation(),
                node.getValue(),
                parent != null ? parent.getName() : null
        );
    }

    private ProductionTreeNode findParentNode(ProductionTreeNode current, ProductionTreeNode target) {
        if (current == null) return null;
        for (ProductionTreeNode child : current.getChildren()) {
            if (child == target) {
                return current;
            }
            ProductionTreeNode result = findParentNode(child, target);
            if (result != null) return result;
        }
        return null;
    }

    public void printTree(ProductionTreeNode node, String prefix) {
        if (node == null) return;

        System.out.println(prefix + node.getName() + " (" + (node.isOperation() ? "Operation" : "Item") + ", Quantity: " + node.getValue() + ")");
        for (ProductionTreeNode child : node.getChildren()) {
            printTree(child, prefix + "  ");
        }
    }

    public String toDot() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph ProductionTree {\n");
        if (root != null) {
            toDot(sb, root);
        }
        sb.append("}\n");
        return sb.toString();
    }

    private void toDot(StringBuilder sb, ProductionTreeNode node) {
        for (ProductionTreeNode child : node.getChildren()) {
            sb.append("\"").append(node.getName()).append("\" -> \"")
                    .append(child.getName()).append("\";\n");
            toDot(sb, child);
        }
    }
    public AVLTree<ProductionTreeNode> buildAVLTreeByDepth() {
        AVLTree<ProductionTreeNode> avlTree = new AVLTree<>();
        PriorityQueue<ProductionTreeNode> priorityQueue = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.getDepth(), a.getDepth()) // Max-Heap based on depth
        );

        calculateDepthAndAddToQueue(root, 0, priorityQueue);

        while (!priorityQueue.isEmpty()) {
            ProductionTreeNode node = priorityQueue.poll();
            avlTree.insert(node); // Insert into AVL Tree based on depth
        }
        return avlTree;
    }

    private void addNodesToAVLTree(ProductionTreeNode node, AVLTree<ProductionTreeNode> avlTree, int depth) {
        if (node == null) return;
        node.setValue(depth); // Set depth as the value for prioritization
        avlTree.insert(node);
        for (ProductionTreeNode child : node.getChildren()) {
            addNodesToAVLTree(child, avlTree, depth + 1);
        }
    }
    public void writeDotFile(String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(toDot());
        }
    }
    public PriorityQueue<ProductionTreeNode> buildPriorityQueueByDepth() {
        PriorityQueue<ProductionTreeNode> priorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(ProductionTreeNode::getDepth) // Min-Heap based on depth
        );
        calculateDepthAndAddToQueue(root, 0, priorityQueue);
        return priorityQueue;
    }

    private void calculateDepthAndAddToQueue(ProductionTreeNode node, int depth, PriorityQueue<ProductionTreeNode> queue) {
        if (node == null) return;

        node.setDepth(depth);
        queue.add(node);

        for (ProductionTreeNode child : node.getChildren()) {
            calculateDepthAndAddToQueue(child, depth + 1, queue);
        }
    }
    public List<ProductionTreeNode> findCriticalPath() {
        if (root == null) {
            return Collections.emptyList(); // Return an empty list if the tree is empty
        }

        List<ProductionTreeNode> criticalPath = new ArrayList<>();
        List<ProductionTreeNode> currentPath = new ArrayList<>();

        findCriticalPathHelper(root, currentPath, criticalPath);

        return criticalPath;
    }
    // Geração de imagens
    public void gerarImagemBOM(String filePath) {
        gerarImagem(filePath, "BOM", false);
    }

    public void gerarImagemBOO(String filePath) {
        gerarImagem(filePath, "BOO", true);
    }

    private void gerarImagem(String filePath, String graphName, boolean isBOO) {
        try {
            MutableGraph graph = mutGraph(graphName).setDirected(true);
            if (isBOO) {
                adicionarNoAoGrafoBOO(root, graph);
            } else {
                adicionarNoAoGrafo(root, graph);
            }
            Graphviz.fromGraph(graph).width(700).render(Format.PNG).toFile(new File(filePath));
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erro ao gerar imagem: " + e.getMessage());
        }
    }

    // Adicionar nós ao gráfico BOM
    private void adicionarNoAoGrafo(ProductionTreeNode node, MutableGraph graph) {
        MutableNode grafoNode = mutNode(node.getName());
        graph.add(grafoNode);
        for (ProductionTreeNode child : node.getChildren()) {
            graph.add(mutNode(child.getName()).addLink(to(grafoNode).with(Arrow.NONE)));
            adicionarNoAoGrafo(child, graph);
        }
    }

    // Adicionar nós ao gráfico BOO
    private void adicionarNoAoGrafoBOO(ProductionTreeNode node, MutableGraph graph) {
        MutableNode grafoNode = mutNode(node.getName()).add(Shape.BOX).add(Label.of(node.getName()));
        graph.add(grafoNode);
        for (ProductionTreeNode child : node.getChildren()) {
            graph.add(mutNode(child.getName()).addLink(to(grafoNode).with(Arrow.NONE)));
            adicionarNoAoGrafoBOO(child, graph);
        }
    }

    private void findCriticalPathHelper(ProductionTreeNode node,
                                        List<ProductionTreeNode> currentPath,
                                        List<ProductionTreeNode> criticalPath) {
        if (node == null) {
            return;
        }

        // Add the current node to the path
        currentPath.add(node);

        // If this is a leaf node, check if the current path is longer than the critical path
        if (node.getChildren().isEmpty()) {
            if (currentPath.size() > criticalPath.size()) {
                criticalPath.clear();
                criticalPath.addAll(currentPath);
            }
        } else {
            // Recur for each child
            for (ProductionTreeNode child : node.getChildren()) {
                findCriticalPathHelper(child, currentPath, criticalPath);
            }
        }

        // Backtrack: remove the current node from the path
        currentPath.remove(currentPath.size() - 1);
    }
    public PriorityQueue<ProductionTreeNode> identifyCriticalPath(boolean ascendingOrder) {
        PriorityQueue<ProductionTreeNode> priorityQueue = new PriorityQueue<>(
                ascendingOrder
                        ? Comparator.comparingInt(ProductionTreeNode::getDepth) // Min-Heap for ascending order
                        : (a, b) -> Integer.compare(b.getDepth(), a.getDepth()) // Max-Heap for descending order
        );

        calculateDepthAndAddToQueue(root, 0, priorityQueue);
        return priorityQueue;
    }


    // Classe interna para os resultados da pesquisa
    public static class SearchResult {
        private final int id;
        private final String name;
        private final boolean isOperation;
        private final double quantity;
        private final String parent;

        public SearchResult(int id, String name, boolean isOperation, double quantity, String parent) {
            this.id = id;
            this.name = name;
            this.isOperation = isOperation;
            this.quantity = quantity;
            this.parent = parent;
        }

        // Getters
        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public boolean isOperation() {
            return isOperation;
        }

        public double getQuantity() {
            return quantity;
        }

        public String getParent() {
            return parent;
        }

        @Override
        public String toString() {
            return "SearchResult{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", isOperation=" + isOperation +
                    ", quantity=" + quantity +
                    ", parent='" + parent + '\'' +
                    '}';
        }
    }

}
