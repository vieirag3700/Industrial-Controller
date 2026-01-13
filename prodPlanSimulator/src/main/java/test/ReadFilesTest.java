package test;

import org.example.Item;
import org.example.Operation;
import org.example.ReadFiles;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.IOException;
import java.util.*;

class ReadFilesTest {

    @Test
    void testLoadItemsFromFile() throws IOException {
        // Setup: Criar um arquivo temporário de teste
        String testFile = "test_items.csv";
        File testData = new File(testFile);
        testData.createNewFile();

        try {
            // Escrever dados de teste no arquivo
            String fileContent = "id;name\n1;Item1\n2;Item2\n3;Item3";
            java.nio.file.Files.write(testData.toPath(), fileContent.getBytes());

            // Mapa de itens a ser preenchido
            Map<Integer, Item> items = new HashMap<>();

            // Chamar o método
            ReadFiles.loadItemsFromFile(testFile, items);

            // Verificar se os itens foram carregados corretamente
            assertEquals(3, items.size(), "Should load 3 items");
            assertTrue(items.containsKey(1), "Should contain Item with ID 1");
            assertEquals("Item1", items.get(1).getName(), "Item name should match");
        } finally {
            testData.delete(); // Limpar o arquivo após o teste
        }
    }

    @Test
    void testLoadOperationsFromFile() throws IOException {
        // Setup: Criar um arquivo temporário de teste
        String testFile = "test_operations.csv";
        File testData = new File(testFile);
        testData.createNewFile();

        try {
            // Escrever dados de teste no arquivo
            String fileContent = "id;name\n1;Operation1\n2;Operation2\n3;Operation3";
            java.nio.file.Files.write(testData.toPath(), fileContent.getBytes());

            // Mapa de operações a ser preenchido
            Map<Integer, Operation> operations = new HashMap<>();

            // Chamar o método
            ReadFiles.loadOperationsFromFile(testFile, operations);

            // Verificar se as operações foram carregadas corretamente
            assertEquals(3, operations.size(), "Should load 3 operations");
            assertTrue(operations.containsKey(1), "Should contain Operation with ID 1");
            assertEquals("Operation1", operations.get(1).getName(), "Operation name should match");
        } finally {
            testData.delete(); // Limpar o arquivo após o teste
        }
    }




    @Test
    void testLoadItemsFromFileWithInvalidData() throws IOException {
        // Setup: Criar arquivo inválido
        String testFile = "invalid_items.csv";
        File testData = new File(testFile);
        testData.createNewFile();

        try {
            // Escrever dados inválidos no arquivo
            String fileContent = "id;name\n1;Item1\ninvalid_row";
            java.nio.file.Files.write(testData.toPath(), fileContent.getBytes());

            // Mapa de itens a ser preenchido
            Map<Integer, Item> items = new HashMap<>();

            // Chamar o método e esperar que ele ignore a linha inválida
            ReadFiles.loadItemsFromFile(testFile, items);

            // Verificar se apenas o item válido foi carregado
            assertEquals(1, items.size(), "Should load only 1 valid item");
            assertTrue(items.containsKey(1), "Should contain Item with ID 1");
        } finally {
            testData.delete();
        }
    }
}
