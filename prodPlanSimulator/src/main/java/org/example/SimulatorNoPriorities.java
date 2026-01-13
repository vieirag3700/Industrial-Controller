package org.example;

import java.util.*;

public class SimulatorNoPriorities {
    // Existing fields
    private final List<ItemOld> items;
    private final List<Machine> machines;
    private final Queue<Task> taskQueue;
    private final Map<String, Task> busyMachines;
    private int currentTime;

    // Armazena o histórico das máquinas usadas por cada item
    private final Map<ItemOld, List<String>> itemWorkstationHistory;
    // Mapa que armazena as transições entre estações de trabalho
    private final Map<String, Map<String, Integer>> flowDependencyMap;

    // New fields to track operation time
    private final MachineManager machineManager;
    private final Map<String, Integer> itemProductionTimes; // To track total production time for each item
    private final Map<Task, Integer> taskEnqueueTime = new HashMap<>();
    private final Map<String, Integer> totalExecutionTimePerOperation = new HashMap<>();
    private final Map<String, Integer> totalWaitingTimePerOperation = new HashMap<>();
    private final Map<String, Integer> operationCount = new HashMap<>();

    // Constructor
    public SimulatorNoPriorities(List<ItemOld> items, List<Machine> machines) {
        this.items = items;
        this.machines = machines;
        this.taskQueue = new LinkedList<>();  // Queue without priority
        this.busyMachines = new HashMap<>();
        this.itemWorkstationHistory = new HashMap<>();
        this.flowDependencyMap = new HashMap<>();
        this.currentTime = 0;

        // Initialize machine manager
        this.machineManager = new MachineManager();
        this.itemProductionTimes = new HashMap<>(); // Initialize item production times

        initializeTasks();
    }

    /**
     * Initializes the task queue with the first operation of each item.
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
                itemProductionTimes.putIfAbsent(item.getIdItem(), 0); // Initialize production time for each item by ID
                taskEnqueueTime.put(task, currentTime);
            }
        }
    }

    /**
     * Runs the simulation, processing tasks until all are completed.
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
    }

    /**
     * Processes tasks in the queue and assigns them to available machines.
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
     * Finds the fastest available machine for the given operation.
     *
     * @param operation the operation name
     * @return the available machine for the operation, or null if none is found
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
     * Assigns a task to the selected machine and updates relevant statistics.
     *
     * @param task   the task to assign
     * @param machine the machine to assign the task to
     */
    private void assignTaskToMachine(Task task, Machine machine) {
        /**
         * assignTaskToMachine Complexity: O(1)
         */
        int taskDuration = machine.getTime();
        int enqueueTime = taskEnqueueTime.getOrDefault(task, currentTime);
        int waitingTime = currentTime - enqueueTime;

        // Store execution and waiting times for this operation
        String operation = task.getOperation();

        // Update total execution time
        totalExecutionTimePerOperation.put(operation,
                totalExecutionTimePerOperation.getOrDefault(operation, 0) + taskDuration);

        // Update total waiting time
        totalWaitingTimePerOperation.put(operation,
                totalWaitingTimePerOperation.getOrDefault(operation, 0) + waitingTime);

        // Move the count of how many times this operation was processed here
        operationCount.put(operation, operationCount.getOrDefault(operation, 0) + 1);

        busyMachines.put(machine.getIdMachine(), task);
        machine.setBusyUntil(currentTime + taskDuration);
        itemWorkstationHistory.get(task.getItem()).add(machine.getIdMachine());
        machineManager.addMachineOperationTime(machine.getIdMachine(), taskDuration);
        itemProductionTimes.put(task.getItem().getIdItem(),
                itemProductionTimes.get(task.getItem().getIdItem()) + taskDuration);

        // Log task assignment details
        System.out.println("--------------------------------------------------");
        System.out.printf("Time: %d - Machine %s is processing:\n", currentTime, machine.getIdMachine());
        System.out.printf("   Item: %s (Priority: %s)\n", task.getItem().getIdItem(), task.getItem().getPriority());
        System.out.printf("   Operation: %s (%d units of time)\n", task.getOperation(), taskDuration);
        System.out.printf("   Waiting Time: %d units of time\n", waitingTime);
        System.out.printf("   Expected to finish by time: %d\n", machine.getAvailableTime());
        System.out.println("--------------------------------------------------");
    }

    /**
     * Updates the availability of machines that have finished their tasks at the current time.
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
                // Log da finalização da tarefa
                System.out.printf("Time: %d - Machine %s has finished processing Item %s\n",
                        currentTime, machine.getIdMachine(), entry.getValue().getItem().getIdItem());

                // Chama o método para lidar com a tarefa finalizada
                handleFinishedTask(machine, entry.getValue());
            }
        }

        for (String machineId : finishedMachines) {
            busyMachines.remove(machineId);
        }
    }

    /**
     * Handles a finished task and adds the next operation to the queue if available.
     *
     * @param machine      the machine that finished the task
     * @param finishedTask the finished task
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
            System.out.printf("Time: %d - Added %s of item %s to the queue\n", currentTime, nextOperation, processedItem.getIdItem());
        } else {
            updateFlowDependency(itemWorkstationHistory.get(processedItem));
            System.out.printf("Time: %d - Item %s has completed all its operations!\n", currentTime, processedItem.getIdItem());
        }
    }

    /**
     * Finds a machine by its ID.
     *
     * @param machineId the ID of the machine to find
     * @return the machine with the specified ID, or null if not found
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
     * Updates the flow dependency between workstations based on the provided history.
     *
     * @param workstationHistory the history of workstations used
     */
    private void updateFlowDependency(List<String> workstationHistory) {
        /**
         * updateFlowDependency Complexity: O(w)
         * - Where 'w' is the number of workstations in the history.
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
     * Displays the average execution and waiting times per operation.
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
                    return Integer.compare(count2, count1); // Ordem decrescente
                })
                .forEach(entry -> {
                    String fromStation = entry.getKey();
                    Map<String, Integer> transitions = entry.getValue();

                    System.out.print(fromStation + ": [");
                    transitions.entrySet().stream()
                            .sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue())) // Ordenar por número de transições
                            .forEach(e -> System.out.printf("(%s, %d), ", e.getKey(), e.getValue()));
                    System.out.println("]");
                });
    }

    // Calcula o tempo total de produção dos itens
    public void calculateTotalProductionTimes() {
        /**
         * calculateTotalProductionTimes Complexity: O(i * log(i))
         * - Where 'i' is the number of items.
         */
        System.out.println("=== Total Production Times for Items ===");

        itemProductionTimes.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    String itemId = entry.getKey();
                    int totalTime = entry.getValue();
                    System.out.printf("Item: %s - Total Production Time: %d units of time\n", itemId, totalTime);
                });
    }
    /**
     * Displays the average execution and waiting times for each operation.
     */
    public void displayOperationStatistics() {
        /**
         * displayOperationStatistics Complexity: O(o)
         * - Where 'o' is the number of unique operations processed.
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
    /**
     * Displays statistics for workstations, sorted by their performance.
     */
    public void displayWorkstationStatistics(){
        /**
         * displayWorkstationStatistics Complexity: O(m log m)
         * - Where 'm' is the number of machines, due to the sorting operation.
         */
        List<Machine> sortedMachines = machineManager.getSortedMachineData(machines);
        machineManager.displayMachineData(sortedMachines);
    }
    /**
     * Returns the list of items being processed in the simulation.
     *
     * @return a list of Item objects
     */
    public List<ItemOld> getItems() {
        /**
         * getItems Complexity: O(1)
         * - This method has constant time complexity as it directly returns the items list.
         */
        return items;
    }
}