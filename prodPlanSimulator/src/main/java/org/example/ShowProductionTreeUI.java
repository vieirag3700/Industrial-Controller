package org.example;

import java.io.File;
import java.util.*;

public class ShowProductionTreeUI implements Runnable {

    private final Controller controller;
    private final Scanner scanner;
    private final Set<String> printedProducts = new HashSet<>(); // Rastreamento de produtos já impressos

    public ShowProductionTreeUI(Controller controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void run() {
        System.out.println("\n------------------------ Árvores de Produção ------------------------");

        List<Boo> boos = getBoosSorted();
        Map<Integer, Boo> booMap = new HashMap<>();
        int index = 1;

        System.out.println("Selecione o Boo que deseja visualizar a árvore de produção:");
        for (Boo boo : boos) {
            Item realItem = boo.getRealItem(boo, controller);
            if (realItem != null && !isPrinted(realItem.getName())) {
                System.out.println(index + " - Árvore de produção para o produto " + realItem.getName() +
                        " de ID: " + boo.getItemId());
                booMap.put(index, boo);
                index++;
                printedProducts.add(realItem.getName()); // Marcar o produto como exibido
            }
        }

        // Nenhum produto encontrado
        if (booMap.isEmpty()) {
            System.out.println("Nenhum produto disponível para exibir a árvore de produção.");
            return;
        }

        System.out.println("0 - Cancelar");
        int escolha = readIntegerFromConsole("Escolha o número correspondente para exibir a árvore de produção: ");

        if (escolha == 0) {
            return;
        }

        Boo selectedBoo = booMap.get(escolha);
        if (selectedBoo == null) {
            System.out.println("Opção inválida. Por favor, tente novamente.");
            return;
        }

        Item realItem = selectedBoo.getRealItem(selectedBoo, controller);
        if (realItem != null) {
            System.out.println("\n------------------------ Árvore de Produção para o produto " + realItem.getName()
                    + " ------------------------\n");
        }

        List<ProductionTree> productionTrees = controller.getProductionTrees();

        if (productionTrees.isEmpty()) {
            ProductionTree tree = new ProductionTree();
            tree.buildTree(controller.getOperationItems(), controller.getSubOperationsMap(), controller.getSubItemsMap());
            controller.addProductionTree(tree);
            productionTrees = controller.getProductionTrees();
        }

        for (ProductionTree productionTree : productionTrees) {
            ProductionTreeNode root = productionTree.getRoot();
            if (root != null && root.getName().equals(selectedBoo.getItemId())) {
                productionTree.printTree(root, "");

                // Alterando o caminho onde a imagem será salva
                String outputPath = "productionTree-BOO.png";
                productionTree.gerarImagemBOO(outputPath); // Passando o novo caminho para salvar a imagem
            }
        }
    }

    private boolean isPrinted(String productName) {
        return printedProducts.contains(productName);
    }

    private List<Boo> getBoosSorted() {
        List<Boo> boos = new ArrayList<>(controller.getBoos()); // Cria uma cópia mutável

        boos.sort((boo1, boo2) -> {
            try {
                int id1 = Integer.parseInt(boo1.getItemId());
                int id2 = Integer.parseInt(boo2.getItemId());
                return Integer.compare(id1, id2);
            } catch (NumberFormatException e) {
                return boo1.getItemId().compareTo(boo2.getItemId());
            }
        });

        return boos;
    }

    // Lê um inteiro do console com validação
    private int readIntegerFromConsole(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada inválida. " + prompt);
            scanner.next();
        }
        return scanner.nextInt();
    }
}
