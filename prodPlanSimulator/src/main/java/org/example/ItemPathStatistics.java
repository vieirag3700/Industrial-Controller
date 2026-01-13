package org.example;

import java.util.*;

/**
 * A classe {@code ItemPathStatistics} calcula e armazena as estatísticas de tempo mínimo e máximo
 * para cada item com base nas operações realizadas em várias máquinas.
 * Ela fornece um método para exibir essas estatísticas.
 */
public class ItemPathStatistics {

    // Classe interna para armazenar as estatísticas de cada item
    public static class ItemStatistics {
        public String itemId;
        public int minTime;
        public int maxTime;

        /**
         * Construtor para criar uma instância de {@code ItemStatistics}.
         *
         * @param itemId o ID do item
         * @param minTime o tempo mínimo de conclusão para o item
         * @param maxTime o tempo máximo de conclusão para o item
         */
        ItemStatistics(String itemId, int minTime, int maxTime) {
            this.itemId = itemId;
            this.minTime = minTime;
            this.maxTime = maxTime;
        }
    }

    // Lista para armazenar as estatísticas dos itens
    public final List<ItemStatistics> itemStatsList = new ArrayList<>();

    /**
     * Construtor da classe {@code ItemPathStatistics} que calcula os caminhos mínimos e máximos
     * para cada item com base nas máquinas fornecidas.
     *
     * @param items a lista de itens a serem processados
     * @param machines a lista de máquinas disponíveis para execução das operações
     */
    public ItemPathStatistics(List<ItemOld> items, List<Machine> machines) {
        calculatePaths(items, machines);
    }

    /**
     * Calcula os tempos mínimos e máximos para cada item com base nas operações e nas máquinas disponíveis.
     *
     * @param items a lista de itens a serem processados
     * @param machines a lista de máquinas disponíveis para execução das operações
     */
    /**
     * calculatePaths Complexity: O(i * o * m) , i is the number of items
     */
    public void calculatePaths(List<ItemOld> items, List<Machine> machines) {
        // Usar um Set para evitar duplicatas de IDs de itens
        Set<String> processedItemIds = new HashSet<>();

        for (ItemOld item : items) {
            // Se o ID do item já foi processado, continue para o próximo
            if (processedItemIds.contains(item.getIdItem())) {
                continue;
            }

            processedItemIds.add(item.getIdItem());
            int minTotalTime = 0;
            int maxTotalTime = 0;

            for (String operation : item.getOperations()) {
                int minTime = findFastestMachineTime(machines, operation);
                int maxTime = findSlowestMachineTime(machines, operation);

                // Acumula os tempos mínimos e máximos para o item
                minTotalTime += minTime;
                maxTotalTime += maxTime;
            }

            // Armazena os dados do item na lista
            itemStatsList.add(new ItemStatistics(item.getIdItem(), minTotalTime, maxTotalTime));
        }
    }

    /**
     * Encontra o menor tempo de execução para uma operação específica entre as máquinas.
     *
     * @param machines a lista de máquinas disponíveis
     * @param operation o nome da operação para a qual o tempo deve ser encontrado
     * @return o menor tempo de execução para a operação; {@code Integer.MAX_VALUE} se a operação não for encontrada
     */
    /**
     * findFastestMachineTime Complexity: O(m)
     */
    public int findFastestMachineTime(List<Machine> machines, String operation) {
        return machines.stream()
                .filter(machine -> machine.getOperationName().equals(operation))
                .mapToInt(Machine::getTime)
                .min()
                .orElse(Integer.MAX_VALUE); // Usa MAX_VALUE caso não encontre a operação
    }

    public List<ItemStatistics> getItemStats() {
        return Collections.unmodifiableList(itemStatsList);
    }

    /**
     * Encontra o maior tempo de execução para uma operação específica entre as máquinas.
     *
     * @param machines a lista de máquinas disponíveis
     * @param operation o nome da operação para a qual o tempo deve ser encontrado
     * @return o maior tempo de execução para a operação; 0 se a operação não for encontrada
     */
    /**
     * findSlowestMachineTime Complexity: O(m)
     */
    public int findSlowestMachineTime(List<Machine> machines, String operation) {
        return machines.stream()
                .filter(machine -> machine.getOperationName().equals(operation))
                .mapToInt(Machine::getTime)
                .max()
                .orElse(0); // Usa 0 caso não encontre a operação
    }

    /**
     * Exibe as estatísticas de tempo mínimo e máximo para cada item.
     * Os resultados são impressos no console.
     */
    /**
     * displayPathStatistics Complexity: O(i log(i))
     */
    public void displayPathStatistics() {
        System.out.println("=== Path Statistics for Items ===");

        // Ordena a lista de estatísticas dos itens pelo ID do item
        itemStatsList.sort(Comparator.comparingInt(stat -> Integer.parseInt(stat.itemId)));

        // Exibe os dados de cada item em uma linha separada
        for (ItemStatistics stats : itemStatsList) {
            System.out.printf("Item: %s, Minimum Completion Time: %d units, Maximum Completion Time: %d units\n",
                    stats.itemId, stats.minTime, stats.maxTime);
        }

        System.out.println("--------------------------------------------------");
    }
}
