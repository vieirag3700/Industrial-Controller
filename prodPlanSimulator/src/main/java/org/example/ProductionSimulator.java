package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
/**
 * The ProductionSimulator class simulates a production environment where items are processed
 * by machines according to predefined tasks and dependencies.
 */
public class ProductionSimulator {
    // Existing fields
    private final List<ItemOld> items;
    private final List<Machine> machines;
    private final PriorityQueue<Task> taskQueue;
    private final Map<String, Task> busyMachines;
    private int currentTime;

    private final Map<ItemOld, List<String>> itemWorkstationHistory;
    private final Map<String, Map<String, Integer>> flowDependencyMap;

    private final MachineManager machineManager;
    private final Map<String, Integer> itemProductionTimes;
    private final Map<Task, Integer> taskEnqueueTime = new HashMap<>();
    private final Map<String, Integer> totalExecutionTimePerOperation = new HashMap<>();
    private final Map<String, Integer> totalWaitingTimePerOperation = new HashMap<>();
    private final Map<String, Integer> operationCount = new HashMap<>();
    /**
     * Constructs a ProductionSimulator with the specified items and machines.
     *
     * @param items   the list of items to be processed
     * @param machines the list of machines available for processing
     */
    public ProductionSimulator(List<ItemOld> items, List<Machine> machines) {
        this.items = items;
        this.machines = machines;
        this.taskQueue = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority).reversed());
        this.busyMachines = new HashMap<>();
        this.itemWorkstationHistory = new HashMap<>();
        this.flowDependencyMap = new HashMap<>();
        this.currentTime = 0;

        this.machineManager = new MachineManager();
        this.itemProductionTimes = new HashMap<>();

        initializeTasks();
    }
    /**
     * Initializes tasks for the items in the simulator by adding them to the task queue.
     */
    private void initializeTasks() {
        /**
         * initializeTasks Complexity: O(n)
         */
        for (ItemOld item : items) {
            if (item.hasMoreOperations()) {
                Task task = new Task(item, item.getNextOperation());
                taskQueue.add(task);
                itemWorkstationHistory.put(item, new ArrayList<>());
                itemProductionTimes.putIfAbsent(item.getIdItem(), 0);
                taskEnqueueTime.put(task, currentTime);
            }
        }
    }
    /**
     * Runs the production simulation, processing tasks until all tasks are completed.
     */
    public void runSimulation() {
        /**
         * runSimulation Complexity: O(t * m)
         */
        System.out.println("=== Starting the Simulation ===");
        while (!taskQueue.isEmpty() || !busyMachines.isEmpty()) {
            processTasks();
            updateMachineAvailability();
            currentTime++;
        }
        System.out.println("=== Simulation Finished ===");
        exportSimulationToFile("simulation_output.txt");

    }
    /**
     * Processes tasks from the task queue and assigns them to available machines.
     */
    private void processTasks() {
        /**
         * processTasks Complexity: O(t * m)
         */
        Iterator<Task> iterator = taskQueue.iterator();
        while (iterator.hasNext()) {
            Task task = iterator.next();
            Machine availableMachine = findFastestAvailableMachineForOperation(task.getOperation());

            if (availableMachine != null) {
                assignTaskToMachine(task, availableMachine);
                iterator.remove();
            }
        }
    }
    /**
     * Finds the fastest available machine that can perform the specified operation.
     *
     * @param operation the operation to be performed
     * @return the fastest available Machine for the operation, or null if none are available
     */
    private Machine findFastestAvailableMachineForOperation(String operation) {
        /**
         * findFastestAvailableMachineForOperation Complexity: O(m)
         */
        return machines.stream()
                .filter(machine -> !busyMachines.containsKey(machine.getIdMachine()) && machine.getOperationName().equals(operation))
                .min(Comparator.comparingInt(Machine::getAvailableTime)
                        .thenComparingInt(Machine::getTime))
                .orElse(null);
    }
    /**
     * Assigns a task to a specified machine and updates the relevant statistics.
     *
     * @param task   the Task to be assigned
     * @param machine the Machine to which the task is assigned
     */
    private void assignTaskToMachine(Task task, Machine machine) {
        /**
         * assignTaskToMachine Complexity: O(1)
         */
        int taskDuration = machine.getTime();
        int enqueueTime = taskEnqueueTime.getOrDefault(task, currentTime);
        int waitingTime = currentTime - enqueueTime;

        String operation = task.getOperation();

        totalExecutionTimePerOperation.put(operation,
                totalExecutionTimePerOperation.getOrDefault(operation, 0) + taskDuration);
        totalWaitingTimePerOperation.put(operation,
                totalWaitingTimePerOperation.getOrDefault(operation, 0) + waitingTime);
        operationCount.put(operation, operationCount.getOrDefault(operation, 0) + 1);

        busyMachines.put(machine.getIdMachine(), task);
        machine.setBusyUntil(currentTime + taskDuration);
        itemWorkstationHistory.get(task.getItem()).add(machine.getIdMachine());
        machineManager.addMachineOperationTime(machine.getIdMachine(), taskDuration);
        itemProductionTimes.put(task.getItem().getIdItem(),
                itemProductionTimes.get(task.getItem().getIdItem()) + taskDuration);

        System.out.println("--------------------------------------------------");
        System.out.printf("Time: %d - Machine %s is processing:\n", currentTime, machine.getIdMachine());
        System.out.printf("   Item: %s (Priority: %s)\n", task.getItem().getIdItem(), task.getItem().getPriority());
        System.out.printf("   Operation: %s (%d units of time)\n", task.getOperation(), taskDuration);
        System.out.printf("   Waiting Time: %d units of time\n", waitingTime);
        System.out.printf("   Expected to finish by time: %d\n", machine.getAvailableTime());
        System.out.println("--------------------------------------------------");
    }
    /**
     * Updates the availability of machines by checking if they have finished processing tasks.
     */
    private void updateMachineAvailability() {
        /**
         * updateMachineAvailability Complexity: O(m)
         */
        List<String> finishedMachines = new ArrayList<>();
        for (Map.Entry<String, Task> entry : busyMachines.entrySet()) {
            String machineId = entry.getKey();
            Machine machine = findMachineById(machineId);

            if (machine != null && machine.getAvailableTime() == currentTime) {
                finishedMachines.add(machineId);
                System.out.printf("Time: %d - Machine %s has finished processing Item %s\n",
                        currentTime, machine.getIdMachine(), entry.getValue().getItem().getIdItem());

                handleFinishedTask(machine, entry.getValue());
            }
        }

        for (String machineId : finishedMachines) {
            busyMachines.remove(machineId);
        }
    }
    /**
     * Handles the completion of a task, updating the item status and potentially queuing the next operation.
     *
     * @param machine      the Machine that has finished processing
     * @param finishedTask the completed Task
     */
    private void handleFinishedTask(Machine machine, Task finishedTask) {
        /**
         * handleFinishedTask Complexity: O(1)
         */
        System.out.printf("Time: %d - Machine %s has finished its task and is now available.\n", currentTime, machine.getIdMachine());

        ItemOld processedItem = finishedTask.getItem();
        if (processedItem.moveToNextOperation()) {
            String nextOperation = processedItem.getNextOperation();
            Task newTask = new Task(processedItem, nextOperation);
            taskQueue.add(newTask);
            taskEnqueueTime.put(newTask, currentTime);
            System.out.printf("Time: %d - Added %s of item %s to the queue (Priority: %s)\n",
                    currentTime, nextOperation, processedItem.getIdItem(), processedItem.getPriority());
        } else {
            updateFlowDependency(itemWorkstationHistory.get(processedItem));
            System.out.printf("Time: %d - Item %s has completed all its operations!\n", currentTime, processedItem.getIdItem());
        }
    }
    /**
     * Finds a machine by its ID.
     *
     * @param machineId the ID of the Machine to find
     * @return the Machine with the specified ID, or null if not found
     */
    private Machine findMachineById(String machineId) {
        /**
         * findMachineById Complexity: O(m)
         */
        return machines.stream()
                .filter(machine -> machine.getIdMachine().equals(machineId))
                .findFirst()
                .orElse(null);
    }
    /**
     * Updates the flow dependency map based on the history of workstations used for a given item.
     *
     * @param workstationHistory the history of workstations for an item
     */
    private void updateFlowDependency(List<String> workstationHistory) {
        /**
         * updateFlowDependency Complexity: O(w)
         * - Where 'w' is the number of workstations.
         */
        if (workstationHistory.size() < 2) return;

        for (int i = 0; i < workstationHistory.size() - 1; i++) {
            String from = workstationHistory.get(i);
            String to = workstationHistory.get(i + 1);

            flowDependencyMap.putIfAbsent(from, new HashMap<>());
            Map<String, Integer> transitions = flowDependencyMap.get(from);
            transitions.put(to, transitions.getOrDefault(to, 0) + 1);
        }
    }
    /**
     * Displays the flow dependencies between workstations based on their usage.
     */
    public void displayFlowDependencies() {
        /**
         * displayFlowDependencies Complexity: O(f * log(f))
         * - Where 'f' is the number of flow dependencies.
         */
        System.out.println("=== Flow Dependencies ===");

        flowDependencyMap.entrySet().stream()
                .sorted((entry1, entry2) -> {
                    int count1 = entry1.getValue().values().stream().mapToInt(Integer::intValue).sum();
                    int count2 = entry2.getValue().values().stream().mapToInt(Integer::intValue).sum();
                    return Integer.compare(count2, count1);
                })
                .forEach(entry -> {
                    String fromStation = entry.getKey();
                    Map<String, Integer> transitions = entry.getValue();

                    System.out.print(fromStation + ": [");
                    transitions.entrySet().stream()
                            .sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()))
                            .forEach(e -> System.out.printf("(%s, %d), ", e.getKey(), e.getValue()));
                    System.out.println("]");
                });
    }
    /**
     * Displays statistics for workstation times after the simulation has finished.
     */
    void displayWorkstationStatistics() {
        /**
         * displayWorkstationStatistics Complexity: O(m * log(m))
         * - Where 'm' is the number of Machines.
         */
        List<Machine> sortedMachines = machineManager.getSortedMachineData(machines);
        machineManager.displayMachineData(sortedMachines);
    }
    /**
     * Displays statistics for operations based on execution and waiting times.
     */
    void displayOperationStatistics() {
        /**
         * displayOperationStatistics Complexity: O(o * log(o))
         * - Where 'o' is the number of operations.
         */
        System.out.println("=== Operation Statistics ===");

        for (String operation : totalExecutionTimePerOperation.keySet()) {
            int totalExecutionTime = totalExecutionTimePerOperation.get(operation);
            int totalWaitingTime = totalWaitingTimePerOperation.getOrDefault(operation, 0);
            int count = operationCount.getOrDefault(operation, 1);

            double averageExecutionTime = (double) totalExecutionTime / count;
            double averageWaitingTime = (count > 0) ? ((double) totalWaitingTime / count) : 0;

            System.out.printf("Operation: %s\n", operation);
            System.out.printf("  Average Execution Time: %.2f units\n", averageExecutionTime);
            System.out.printf("  Average Waiting Time: %.2f units\n", averageWaitingTime);
            System.out.println("--------------------------------------------------");
        }
    }
    public void exportSimulationToFile(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (ItemOld item : items) {
                StringBuilder line = new StringBuilder();
                line.append(item.getIdItem()).append(";");
                List<String> history = itemWorkstationHistory.get(item);

                for (String operation : history) {
                    line.append("ON,").append(operation).append(";");
                    line.append("OP,").append(operation).append(";");
                    line.append("OFF;");
                }
                writer.write(line.toString());
                writer.write("\n");
            }
            System.out.println("Simulation results exported to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
    /**
     * Returns the list of items currently being processed in the simulator.
     *
     * @return a List of Item objects representing the items in the simulation
     * Complexity: O(1)
     */
    public List<ItemOld> getItems() {
        return items;
    }

}
