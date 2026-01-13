package org.example;

import java.util.*;

public class MachineManager {

    private final Map<String, Integer> machineOperationTimes = new HashMap<>();
    private int totalExecutionTime = 0;

    // Add operation time for a specific machine
    /**
     * addMachineOperationTime Complexity: O(1)
     */
    public void addMachineOperationTime(String machineId, int time) {
        machineOperationTimes.put(machineId, machineOperationTimes.getOrDefault(machineId, 0) + time);
        totalExecutionTime += time;
    }

    public int getTotalExecutionTime() {
        return totalExecutionTime;
    }
    /**
     * calculateMachineData Complexity: O(m)
     */
    public void calculateMachineData(List<Machine> machines) {
        // Calculate percentages for each machine based on the total execution time
        for (Machine machine : machines) {
            int operationTime = machineOperationTimes.getOrDefault(machine.getIdMachine(), 0);
            double percentageOfTotal = totalExecutionTime > 0 ? (double) operationTime / totalExecutionTime * 100 : 0;
            machine.setPercentageOfTotal(percentageOfTotal);
        }
    }
    /**
     * getSortedMachineData Complexity: O(m log(m))
     */
    public List<Machine> getSortedMachineData(List<Machine> machines) {
        calculateMachineData(machines); // Calculate data before sorting

        // Sort machines based on the percentage of total execution time
        machines.sort(Comparator.comparingDouble(Machine::getPercentageOfTotal));
        return machines;
    }
    /**
     * displayWorkstationStatistics Complexity: O(m log(m))
     */
    public void displayWorkstationStatistics(List<Machine> machine) {
        //List<Machine> sortedMachines = machineManager.getSortedMachineData(machines);
        //machineManager.displayMachineData(sortedMachines);

        machine.sort(Comparator.comparingDouble(Machine::getTime));
        double totalValue = machine.stream()
                .mapToDouble(Machine::getTime)
                .sum();

        for (Machine machines : machine) {
            double percentage = (machines.getTime() / totalValue) * 100;
            System.out.printf("Name: %s, Value: %d, Percentage: %.2f%%\n",
                    machines.getIdMachine(), machines.getTime(), percentage);
        }
    }
    /**
     * displayMachineData Complexity: O(m log(m))
     */

    public void displayMachineData(List<Machine> machines) {
        // Ensure the data is sorted
        List<Machine> sortedMachines = getSortedMachineData(machines);
        System.out.printf("%-15s %-10s %-11s %-15s%n", "Machine ID", "Time", "Percentage", "Operation Name");

        for (Machine machine : machines) {
            int operationTime = machineOperationTimes.getOrDefault(machine.getIdMachine(), 0);
            System.out.printf("%-15s %-10d %8.2f%% %15s%n", machine.getIdMachine(), operationTime, machine.getPercentageOfTotal(), machine.getOperationName()
            );
        }
    }


}
