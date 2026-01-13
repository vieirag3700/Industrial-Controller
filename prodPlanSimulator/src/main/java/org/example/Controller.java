// Controller.java
package org.example;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class Controller {
    private final Map<Integer, Item> items = new HashMap<>();
    private final Map<Integer, Operation> operations = new HashMap<>();
    private final Map<Operation, List<Object>> operationItems = new HashMap<>();
    private final Map<Operation, Map<Operation, Double>> subOpsMap = new HashMap<>();
    private final Map<Operation, Map<Item, Double>> subItemsMap = new HashMap<>();

    public Controller() {
        try {
            ReadFiles.loadItemsFromFile("items.csv", items);
            ReadFiles.loadOperationsFromFile("operations.csv", operations);
            ReadFiles.readBooData("boo_v2.csv", operations, items, operationItems, subOpsMap, subItemsMap);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Operation> getOperations() {
        return new ArrayList<>(operations.values());
    }

    public List<Item> getMaterials() {
        return new ArrayList<>(items.values());
    }

    public List<Boo> getBoos() {
        List<Boo> boos = new ArrayList<>();
        for (Operation operation : operations.values()) {
            for (Map.Entry<Operation, List<Object>> entry : operationItems.entrySet()) {
                Operation op = entry.getKey();
                List<Object> details = entry.getValue();
                Item item = (Item) details.get(0);
                double quantity = (double) details.get(1);
                boos.add(new Boo(op.getId(), String.valueOf(item.getId()), quantity, null, null));
            }
        }
        return boos;
    }

    public Map<Operation, List<Object>> getOperationItems() {
        return operationItems;
    }

    public Map<Operation, Map<Operation, Double>> getSubOperationsMap() {
        return subOpsMap;
    }

    public Map<Operation, Map<Item, Double>> getSubItemsMap() {
        return subItemsMap;
    }

    public void addProductionTree(ProductionTree tree) {
        // Implementação fictícia para adicionar uma árvore de produção
    }

    public List<ProductionTree> getProductionTrees() {
        return List.of(new ProductionTree());
    }
    public Map<Integer, Item> getItems() {
        return items;
    }
    public Map<Integer, Operation> getOperations1() {
        return operations;
    }
}