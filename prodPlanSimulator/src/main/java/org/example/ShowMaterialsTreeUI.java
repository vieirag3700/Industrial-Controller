package org.example;

import java.io.File;
import java.util.*;

public class ShowMaterialsTreeUI implements Runnable {

    private final Controller controller;
    private final Scanner scanner;

    public ShowMaterialsTreeUI(Controller controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void run() {
        System.out.println("\n------------------------ Árvores de Materiais ------------------------");

        // Obtém e ordena os objetos Boo
        List<Boo> boos = getBoosSorted();
        if (boos.isEmpty()) {
            System.out.println("Nenhum Boo encontrado.");
            return;
        }

        // Mapeia as opções do menu, rastreando duplicados
        Map<Integer, Boo> booMap = new HashMap<>();
        Set<String> seenIds = new HashSet<>(); // Controle de duplicados
        int index = 1;

        System.out.println("Selecione o Boo que deseja visualizar a árvore de materiais:");
        for (Boo boo : boos) {
            if (seenIds.contains(boo.getItemId())) {
                continue; // Ignorar itens com IDs duplicados
            }

            Item realItem = boo.getRealItem(boo, controller);
            if (realItem != null) {
                System.out.println(index + " - Árvore de materiais para o produto " + realItem.getName() +
                        " de ID: " + boo.getItemId());
                booMap.put(index, boo);
                seenIds.add(boo.getItemId()); // Adicionar o ID ao conjunto de IDs já processados
                index++;
            }
        }

        System.out.println("0 - Cancelar");

        // Lê e valida a escolha do usuário
        int escolha = readIntegerFromConsole("Escolha o número da lista de operações que deseja exibir a árvore de materiais: ");
        if (escolha == 0) {
            System.out.println("Operação cancelada.");
            return;
        }

        Boo selectedBoo = booMap.get(escolha);
        if (selectedBoo == null) {
            System.out.println("Opção inválida. Por favor, tente novamente.");
            return;
        }

        // Exibe a árvore de materiais do produto selecionado
        Item realItem = selectedBoo.getRealItem(selectedBoo, controller);
        if (realItem != null) {
            System.out.println("\n------------------------ Árvore de Materiais para o produto " + realItem.getName()
                    + " ------------------------\n");
        }

        // Gera e imprime as árvores de produção, se necessário
        List<ProductionTree> productionTrees = controller.getProductionTrees();
        if (productionTrees.isEmpty()) {
            ProductionTree tree = new ProductionTree();
            tree.buildTree(controller.getOperationItems(), controller.getSubOperationsMap(), controller.getSubItemsMap());
            controller.addProductionTree(tree);
            productionTrees = controller.getProductionTrees();
        }

        // Busca e imprime a árvore correspondente ao Boo selecionado
        boolean treeFound = false;
        for (ProductionTree productionTree : productionTrees) {
            ProductionTreeNode root = productionTree.getRoot();
            if (root != null && root.getName().equals(selectedBoo.getItemId())) {
                treeFound = true;
                productionTree.printTree(root, "");

                // Alterando o caminho onde a imagem será salva
                String outputPath = "productionTree-BOM.png";
                productionTree.gerarImagemBOM(outputPath); // Passando o novo caminho para salvar a imagem
                break;
            }
        }

        if (!treeFound) {
            System.out.println("Nenhuma árvore de materiais encontrada para o produto selecionado.");
        }
    }

    /**
     * Retorna uma lista ordenada de objetos Boo.
     */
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

    /**
     * Lê um número inteiro do console com validação.
     */
    private int readIntegerFromConsole(String prompt) {
        System.out.print(prompt);
        while (true) {
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.print("Entrada inválida. " + prompt);
                scanner.next();
            }
        }
    }
}
