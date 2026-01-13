package test;

import org.example.ProductionTree;
import org.example.ProductionTreeNode;
import org.example.ProductionTreeUpdater;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductionTreeUpdaterTest {

    private ProductionTree productionTree;
    private ProductionTreeUpdater updater;

    @BeforeEach
    void setUp() {
        // Setup inicial com uma árvore de produção e alguns nós
        productionTree = new ProductionTree();

        // Criar nós de exemplo
        ProductionTreeNode rootNode = new ProductionTreeNode(1, "Root", 100.0, true);
        ProductionTreeNode childNode1 = new ProductionTreeNode(2, "Child 1", 50.0, false);
        ProductionTreeNode childNode2 = new ProductionTreeNode(3, "Child 2", 30.0, false);

        // Configurar a árvore com alguns filhos
        rootNode.addChild(childNode1);
        rootNode.addChild(childNode2);

        // Definir o root da árvore
        productionTree.setRoot(rootNode);

        // Criar o updater
        updater = new ProductionTreeUpdater(productionTree);
    }

    // AC1: Testa se a quantidade de um material pode ser atualizada no nó correspondente
    @Test
    void testUpdateQuantity_ValidNode() {
        // Atualiza a quantidade do nó com ID 2 (Child 1)
        boolean updated = updater.updateQuantity(2, 75.0);

        // Verifica se a atualização foi realizada com sucesso
        assertTrue(updated);
        assertEquals(75.0, productionTree.getRoot().getChildren().get(0).getValue(), "A quantidade do Child 1 não foi atualizada corretamente.");
    }

    // AC1: Testa se a quantidade de um material que não existe na árvore não é atualizada
    @Test
    void testUpdateQuantity_InvalidNode() {
        // Tenta atualizar um nó com ID inexistente
        boolean updated = updater.updateQuantity(99, 75.0);

        // Verifica que o nó não foi encontrado e a atualização não ocorreu
        assertFalse(updated);
    }

    // AC2: Testa se a atualização de um nó afeta adequadamente os nós filhos, se necessário
    @Test
    void testCascadingUpdates() {
        // Simula uma mudança na quantidade do nó raiz, que afeta os filhos
        boolean updated = updater.updateQuantity(1, 200.0);

        // Verifica se a quantidade do nó raiz foi atualizada
        assertTrue(updated);
        assertEquals(200.0, productionTree.getRoot().getValue(), "A quantidade do nó raiz não foi atualizada corretamente.");

        // Verifica que os filhos também sofreram as mudanças necessárias
        assertEquals(50.0, productionTree.getRoot().getChildren().get(0).getValue(), "A quantidade do Child 1 não foi atualizada corretamente.");
        assertEquals(30.0, productionTree.getRoot().getChildren().get(1).getValue(), "A quantidade do Child 2 não foi atualizada corretamente.");
    }

    // AC2: Testa se, ao atualizar a quantidade de um nó filho, não há efeito inesperado nos outros nós
    @Test
    void testUpdateChildQuantity() {
        // Atualiza a quantidade de Child 1
        boolean updated = updater.updateQuantity(2, 80.0);

        // Verifica se a atualização ocorreu no nó correto
        assertTrue(updated);
        assertEquals(80.0, productionTree.getRoot().getChildren().get(0).getValue(), "A quantidade do Child 1 não foi atualizada corretamente.");

        // Verifica que o outro nó (Child 2) não foi alterado
        assertEquals(30.0, productionTree.getRoot().getChildren().get(1).getValue(), "A quantidade do Child 2 foi alterada indevidamente.");
    }

    // AC2: Testa se a atualização de um nó com dependências é tratada corretamente
    @Test
    void testUpdateNodeWithDependencies() {
        // Adiciona um nó filho ao Child 1
        ProductionTreeNode grandChildNode = new ProductionTreeNode(4, "GrandChild 1", 20.0, false);
        productionTree.getRoot().getChildren().get(0).addChild(grandChildNode);

        // Atualiza a quantidade do nó com ID 2 (Child 1)
        boolean updated = updater.updateQuantity(2, 90.0);

        // Verifica se a atualização foi realizada com sucesso
        assertTrue(updated);
        assertEquals(90.0, productionTree.getRoot().getChildren().get(0).getValue(), "A quantidade do Child 1 não foi atualizada corretamente.");

        // Verifica que o nó filho (GrandChild 1) não foi alterado
        assertEquals(20.0, productionTree.getRoot().getChildren().get(0).getChildren().get(0).getValue(), "A quantidade do GrandChild 1 foi alterada indevidamente.");
    }

    @Test
    public void testUpdateQuantity() {
        // Testa a atualização de quantidade de um nó específico
        boolean result = updater.updateQuantity(2, 60);  // Atualiza o nó com opId = 2
        assertTrue(result, "A atualização da quantidade deveria ser bem-sucedida.");

        // Verifica se a quantidade foi atualizada corretamente
        ProductionTreeNode child = productionTree.getRoot().getChildren().get(0);
        assertEquals(60, child.getValue(), "A quantidade do nó filho 1 deveria ser 60.");
    }

    @Test
    public void testUpdateQuantityNotFound() {
        // Testa a tentativa de atualizar um nó que não existe
        boolean result = updater.updateQuantity(999, 50);  // ID inválido
        assertFalse(result, "A atualização deveria falhar pois o ID não existe.");
    }

    @Test
    public void testUpdateChildNode() {
        ProductionTreeNode root = new ProductionTreeNode(1, "Root", 100, true);
        ProductionTreeNode child = new ProductionTreeNode(2, "Child", 50, false);
        root.addChild(child);
        productionTree.setRoot(root);

        ProductionTreeUpdater updater = new ProductionTreeUpdater(productionTree);
        boolean result = updater.updateQuantity(2, 45);

        assertTrue(result, "A atualização da quantidade deveria ser bem-sucedida.");
        assertEquals(45, child.getValue(), "A quantidade do nó filho deveria ser 45.");
    }

    @Test
    public void testUpdateWithDependencies() {
        // Testa a atualização de um nó com dependências de quantidade
        updater.updateQuantity(3, 45);  // Atualiza o nó com opId = 3

        // Verifica se a quantidade foi atualizada corretamente
        ProductionTreeNode child2 = productionTree.getRoot().getChildren().get(1);
        assertEquals(45, child2.getValue(), "A quantidade do nó filho 2 deveria ser 45.");
    }
}