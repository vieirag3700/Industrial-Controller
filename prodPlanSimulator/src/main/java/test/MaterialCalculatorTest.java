package test;

import org.example.MaterialCalculator;
import org.example.ProductionTree;
import org.example.ProductionTreeNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

public class MaterialCalculatorTest {

    private ProductionTree productionTree;
    private MaterialCalculator materialCalculator;

    @BeforeEach
    public void setUp() {
        // Cria a árvore de produção
        productionTree = new ProductionTree();
        productionTree.setRoot(new ProductionTreeNode(1, "Root", 100, true)); // Nó raiz

        // Adiciona nós filhos (materiais)
        ProductionTreeNode material1 = new ProductionTreeNode(2, "Material A", 50, false);  // Material A
        ProductionTreeNode material2 = new ProductionTreeNode(3, "Material B", 30, false);  // Material B

        productionTree.getRoot().addChild(material1);
        productionTree.getRoot().addChild(material2);

        // Adiciona mais filhos para o material1
        ProductionTreeNode material1_1 = new ProductionTreeNode(4, "Material A", 25, false);  // Material A
        material1.addChild(material1_1);

        // Cria o calculador
        materialCalculator = new MaterialCalculator(productionTree);
    }

    @Test
    public void testCalculateTotalMaterials() {
        // Testa o cálculo total de materiais
        Map<String, Double> materialTotals = materialCalculator.calculateTotalMaterials();

        // Verifica se as quantidades totais de cada material estão corretas
        assertEquals(75, materialTotals.get("Material A"), "A quantidade total de Material A deve ser 75.");
        assertEquals(30, materialTotals.get("Material B"), "A quantidade total de Material B deve ser 30.");
    }

    @Test
    public void testCalculateTotalSum() {
        // Testa a soma total das quantidades de materiais
        double totalSum = materialCalculator.calculateTotalSum();
        assertEquals(105, totalSum, "A soma total de todos os materiais deve ser 105.");
    }

    @Test
    public void testCalculateTotalMaterialsWithEmptyTree() {
        // Testa o cálculo de materiais quando a árvore está vazia
        ProductionTree emptyTree = new ProductionTree();
        MaterialCalculator emptyCalculator = new MaterialCalculator(emptyTree);

        Map<String, Double> materialTotals = emptyCalculator.calculateTotalMaterials();
        assertTrue(materialTotals.isEmpty(), "A lista de totais de materiais deve estar vazia.");
    }

    @Test
    public void testCalculateMaterialsForSingleMaterial() {
        // Testa o cálculo quando a árvore possui apenas um material
        ProductionTree singleMaterialTree = new ProductionTree();
        ProductionTreeNode root = new ProductionTreeNode(1, "Root", 100, true);
        ProductionTreeNode material1 = new ProductionTreeNode(2, "Material A", 50, false);
        root.addChild(material1);

        singleMaterialTree.setRoot(root);
        MaterialCalculator singleMaterialCalculator = new MaterialCalculator(singleMaterialTree);

        Map<String, Double> materialTotals = singleMaterialCalculator.calculateTotalMaterials();
        assertEquals(50, materialTotals.get("Material A"), "A quantidade total de Material A deve ser 50.");
    }

    @Test
    public void testMultipleMaterialTypes() {
        // Testa o cálculo com múltiplos tipos de materiais
        ProductionTree multiMaterialTree = new ProductionTree();
        ProductionTreeNode root = new ProductionTreeNode(1, "Root", 100, true);

        ProductionTreeNode material1 = new ProductionTreeNode(2, "Material A", 50, false);
        ProductionTreeNode material2 = new ProductionTreeNode(3, "Material B", 30, false);

        root.addChild(material1);
        root.addChild(material2);

        ProductionTreeNode material1_1 = new ProductionTreeNode(4, "Material A", 20, false); // Material A
        material1.addChild(material1_1);

        multiMaterialTree.setRoot(root);
        MaterialCalculator multiMaterialCalculator = new MaterialCalculator(multiMaterialTree);

        Map<String, Double> materialTotals = multiMaterialCalculator.calculateTotalMaterials();
        assertEquals(70, materialTotals.get("Material A"), "A quantidade total de Material A deve ser 70.");
        assertEquals(30, materialTotals.get("Material B"), "A quantidade total de Material B deve ser 30.");
    }

    @Test
    public void testEmptyMaterialNode() {
        ProductionTreeNode root = new ProductionTreeNode(1, "Root", 0, true);
        ProductionTreeNode material1 = new ProductionTreeNode(2, "Material A", 0, false);
        root.addChild(material1);

        ProductionTree emptyMaterialTree = new ProductionTree();
        emptyMaterialTree.setRoot(root);

        MaterialCalculator emptyMaterialCalculator = new MaterialCalculator(emptyMaterialTree);
        Map<String, Double> materialTotals = emptyMaterialCalculator.calculateTotalMaterials();

        assertTrue(materialTotals.values().stream().allMatch(quantity -> quantity == 0), "Não deve haver materiais com quantidade maior que zero.");
    }

    @Test
    public void testNestedMaterials() {
        // Testa materiais em várias camadas de profundidade
        ProductionTree deepTree = new ProductionTree();
        ProductionTreeNode root = new ProductionTreeNode(1, "Root", 100, true);
        ProductionTreeNode material1 = new ProductionTreeNode(2, "Material A", 50, false);
        ProductionTreeNode material2 = new ProductionTreeNode(3, "Material B", 30, false);

        root.addChild(material1);
        root.addChild(material2);

        ProductionTreeNode material1_1 = new ProductionTreeNode(4, "Material A", 25, false);  // Material A
        ProductionTreeNode material1_2 = new ProductionTreeNode(5, "Material A", 15, false);  // Material A
        material1.addChild(material1_1);
        material1.addChild(material1_2);

        deepTree.setRoot(root);
        MaterialCalculator deepTreeCalculator = new MaterialCalculator(deepTree);

        Map<String, Double> materialTotals = deepTreeCalculator.calculateTotalMaterials();
        assertEquals(90, materialTotals.get("Material A"), "A quantidade total de Material A deve ser 90.");
        assertEquals(30, materialTotals.get("Material B"), "A quantidade total de Material B deve ser 30.");
    }

    @Test
    public void testUpdateMaterialQuantitiesAndRecalculate() {
        // Testa o comportamento após atualizar a quantidade de materiais e recalcular
        ProductionTreeNode root = new ProductionTreeNode(1, "Root", 100, true);
        ProductionTreeNode material1 = new ProductionTreeNode(2, "Material A", 50, false);
        root.addChild(material1);

        ProductionTree updateTree = new ProductionTree();
        updateTree.setRoot(root);

        MaterialCalculator updateCalculator = new MaterialCalculator(updateTree);

        // Verifica o total antes de atualizar
        Map<String, Double> materialTotalsBefore = updateCalculator.calculateTotalMaterials();
        assertEquals(50, materialTotalsBefore.get("Material A"), "A quantidade total de Material A deve ser 50.");

        // Atualiza a quantidade do material
        material1.setValue(80);

        // Recalcula o total após atualização
        Map<String, Double> materialTotalsAfter = updateCalculator.calculateTotalMaterials();
        assertEquals(80, materialTotalsAfter.get("Material A"), "A quantidade total de Material A deve ser 80 após atualização.");
    }
}