package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A classe {@code ExecutionTimeByOperation} é responsável por calcular e armazenar
 * o tempo total de execução e a contagem de máquinas para cada operação.
 * Ela lê os dados das máquinas a partir de um arquivo CSV e organiza as informações
 * para análise posterior.
 */
public class ExecutionTimeByOperation {
    // Mapa para armazenar o tempo total e contagem por operação
    public final Map<String, Integer> totalExecutionTimePerOperation = new HashMap<>();
    public final Map<String, Integer> operationCount = new HashMap<>();
    private final Map<String, List<Machine>> machinesByOperation = new HashMap<>();

    /**
     * Calcula os tempos de execução e a porcentagem por operação a partir do arquivo CSV especificado.
     *
     * Este método lê as máquinas de um arquivo CSV, agrupa as máquinas por operação,
     * calcula o tempo total e a contagem de ocorrências para cada operação, e exibe
     * os resultados no console.
     *
     * @param filePath o caminho do arquivo CSV que contém as informações das máquinas
     */
    /**
     * calculateExecutionTimesByOperation Complexity: O(n)
     */
    public void calculateExecutionTimesByOperation(String filePath) {
        List<Machine> machines = CSVReader.readMachinesFromCSV(filePath);

        // Agrupa máquinas por operação e calcula tempo total por operação
        for (Machine machine : machines) {
            String operation = machine.getOperationName();
            int time = machine.getTime();

            // Agrupa as máquinas por operação
            machinesByOperation.computeIfAbsent(operation, k -> new ArrayList<>()).add(machine);

            // Calcula o tempo total e conta as ocorrências para a operação
            totalExecutionTimePerOperation.put(operation,
                    totalExecutionTimePerOperation.getOrDefault(operation, 0) + time);
            operationCount.put(operation,
                    operationCount.getOrDefault(operation, 0) + 1);
        }

        // Calcula e exibe o tempo total, médio e porcentagem de cada máquina
        System.out.println("=== Execution Times by Operation ===");
        for (String operation : totalExecutionTimePerOperation.keySet()) {
            int totalExecutionTime = totalExecutionTimePerOperation.get(operation);
            int count = operationCount.get(operation);
            double averageExecutionTime = (double) totalExecutionTime / count;

            System.out.printf("Operation: %s\n", operation);
            System.out.printf("  Total Execution Time: %d units\n", totalExecutionTime);
            System.out.printf("  Average Execution Time: %.2f units\n", averageExecutionTime);

            // (Comentado) Calcula a porcentagem de tempo de cada máquina para a operação
//            for (Machine machine : machinesByOperation.get(operation)) {
//                double percentage = (machine.getTime() / (double) totalExecutionTime) * 100;
//                machine.setPercentageOfTotal(percentage); // Atualiza o valor na classe Machine
//
//                System.out.printf("    Machine %s - Time: %d units (%.2f%% of total)\n",
//                        machine.getIdMachine(), machine.getTime(), percentage);
//            }
            System.out.println("--------------------------------------------------");
        }
    }
}
