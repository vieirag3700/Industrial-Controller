package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RunSearch {

    private Map<Integer, Item> items;
    private Map<Integer, Operation> operations;
    private ProductionTree productionTree;

    public RunSearch() {
        items = new HashMap<>();
        operations = new HashMap<>();
        productionTree = new ProductionTree();
        try {
            // Caminhos dos arquivos CSV
            String itemsFile = "items.csv";
            String operationsFile = "operations.csv";
            String booFile = "boo_v2.csv";

            // Inicializar mapas para a árvore de produção
            Map<Operation, List<Object>> operationItems = new HashMap<>();
            Map<Operation, Map<Operation, Double>> subOpsMap = new HashMap<>();
            Map<Operation, Map<Item, Double>> subItemsMap = new HashMap<>();

            // Carregar dados dos arquivos CSV
            ReadFiles.loadItemsFromFile(itemsFile, items);
            ReadFiles.loadOperationsFromFile(operationsFile, operations);
            ReadFiles.readBooData(booFile, operations, items, operationItems, subOpsMap, subItemsMap);

            // Construir a árvore de produção
            productionTree.buildTree(operationItems, subOpsMap, subItemsMap);
        } catch (Exception e) {
            System.err.println("Erro ao carregar os dados ou construir a árvore de produção: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void run() {
        // Exibir a árvore de produção
        System.out.println("Árvore de Produção:");
        productionTree.printTree(productionTree.getRoot(), "");

        // Testar busca por ID
        int searchId = 11; // Exemplo de ID baseado no arquivo operations.csv
        System.out.println("\nBusca por ID:");
        ProductionTree.SearchResult resultById = productionTree.searchById(searchId);
        if (resultById != null) {
            System.out.println(resultById);
        } else {
            System.out.println("Nenhum nó encontrado para o ID: " + searchId);
        }

        // Testar busca por nome
        String searchName = "cut bench seat"; // Nome baseado no arquivo operations.csv
        System.out.println("\nBusca por Nome:");
        List<ProductionTree.SearchResult> resultsByName = productionTree.searchByName(searchName);
        if (!resultsByName.isEmpty()) {
            for (ProductionTree.SearchResult result : resultsByName) {
                System.out.println(result);
            }
        } else {
            System.out.println("Nenhum nó encontrado para o nome: " + searchName);
        }
    }
}
