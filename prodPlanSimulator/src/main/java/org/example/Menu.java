package org.example;

import org.example.pertcpm.Activity;
import org.example.pertcpm.BuildGraphUI;
import org.example.pertcpm.GraphController;

import java.util.*;
import java.io.IOException;

import static org.example.ProductionTreeToDot.generateDotAndSvgForTree;

public class Menu {

    static void menu() {
        Scanner scanner = new Scanner(System.in);
        List<ItemOld> itemsOld = CSVReader.readItemsFromCSV("articles.csv");
        List<Machine> machines = CSVReader.readMachinesFromCSV("workstations.csv");
        Boolean priority = false;
        Boolean flag = false;
        QualityCheckManager qualityCheckManager = new QualityCheckManager(); // Instantiate QualityCheckManager
        QualityCheckUI qualityCheckUI = new QualityCheckUI(qualityCheckManager); // Instantiate QualityCheckUI with manager

        // Create simulator
        ProductionSimulator simulator = new ProductionSimulator(itemsOld, machines);
        SimulatorNoPriorities simulatorus2 = new SimulatorNoPriorities(itemsOld, machines);


        String itemsFile = "items.csv";
        String operationsFile = "operations.csv";
        String booFile = "boo_v2.csv";
        String activitiesFile = "small_project.csv";

        // Data structures
        Map<Integer, Item> items = new HashMap<>();
        Map<Integer, Operation> operations = new HashMap<>();
        Map<Operation, List<Object>> operationItems = new HashMap<>();
        Map<Operation, Map<Operation, Double>> subOpsMap = new HashMap<>();
        Map<Operation, Map<Item, Double>> subItemsMap = new HashMap<>();

        // Load data
        try {
            ReadFiles.loadItemsFromFile(itemsFile, items);
            ReadFiles.loadOperationsFromFile(operationsFile, operations);
            ReadFiles.readBooData(booFile, operations, items, operationItems, subOpsMap, subItemsMap);
            ReadFilesGraph.loadGraphFromCSV(activitiesFile);
        } catch (IOException e) {
            System.err.println("Error reading files: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error in readBooData: " + e.getMessage());
            e.printStackTrace(); // Optional: Prints the full stack trace for debugging.
        }

        // Build the production tree
        ProductionTree productionTree = new ProductionTree();
        productionTree.buildTree(operationItems, subOpsMap, subItemsMap);

        // Instantiate UIs for US12 and US13
        ProductionTreeUpdaterUI productionTreeUpdaterUI = new ProductionTreeUpdaterUI(new ProductionTreeUpdater(productionTree));
        MaterialCalculatorUI materialCalculatorUI = new MaterialCalculatorUI(new MaterialCalculator(productionTree));

        boolean isGraphLoaded = false;

        int option = -1;

        while (option != 0) {
            System.out.println("===== Main Menu =====");
            System.out.println("1. Start Simulation (USEI02)");
            System.out.println("2. Show the total production time for the items (USEI03)");
            System.out.println("3. Show execution time by each operation (USEI04)");
            System.out.println("4. Show workstation statistics (USEI05)");
            System.out.println("5. Show operation statistics (USEI06)");
            System.out.println("6. Flow analysis (USEI07)");
            System.out.println("7. Start Simulation With Priorities (USEI02B)");
            System.out.println("----------------------SPRINT2---------------------------");
            System.out.println("8. Build Tree (USEI08)");
            System.out.println("9. Search operations or materials (USEI09)");
            System.out.println("10. Show Material Quantities (USEI10)");
            System.out.println("11. Quality check (USEI11)");
            System.out.println("12. Update Material Quantities (USEI12)");
            System.out.println("13. Material Calculator (USEI13)");
            System.out.println("14. Identify and prioritize critical path operations (USEI14)");
            System.out.println("15. AVLTree (USEI15)");
            System.out.println("16. Run BOM (USLP04)");
            System.out.println("----------------------SPRINT3---------------------------");
            System.out.println("17. Create a PERT/CPM Graph (USEI17)");
            System.out.println("18. Detect Circular Dependencies (USEI18)");
            System.out.println("19. Topological sort of project activities (USEI19)");
            System.out.println("20. Calculate Earliest and Latest Start and Finish Times (USEI20)");
            System.out.println("21. Export Schedule to CSV (USEI21)");
            System.out.println("22. Display Duration and Critical Path (USEI22)");
            System.out.println("23. Bottlenecks (USEI23)");
            System.out.println("24. Simulate Project Delays and their Impact (USEI24)");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            option = scanner.nextInt();
            scanner.nextLine();  // Consume the newline

            switch (option) {
                case 1:
                    // Run simulation (USEI02)
                    simulatorus2.runSimulation();
                    System.out.println("Simulation completed.");
                    priority = true;
                    flag = true;
                    break;
                case 2:
                    ItemPathStatistics pathStatistics = new ItemPathStatistics(itemsOld, machines);
                    pathStatistics.displayPathStatistics();
                    break;
                case 3:
                    ExecutionTimeByOperation analyzer = new ExecutionTimeByOperation();
                    String filePath = "workstations.csv";
                    analyzer.calculateExecutionTimesByOperation(filePath);
                    break;
                case 4:
                    // Flow analysis
                    if (!flag) {
                        System.out.println("Error: No items or machines loaded. Please initialize the simulation first.");
                    } else {
                        if (priority) {
                            simulatorus2.displayWorkstationStatistics();
                        } else {
                            simulator.displayWorkstationStatistics();
                        }
                    }
                    break;
                case 5:
                    if (!flag) {
                        System.out.println("Error: No items or machines loaded. Please initialize the simulation first.");
                    } else {
                        if (priority) {
                            simulatorus2.displayOperationStatistics();
                        } else {
                            simulator.displayOperationStatistics();
                        }
                    }
                    break;
                case 6:
                    FlowAnalyzer analyzer1 = new FlowAnalyzer();
                    analyzer1.analyzeFlowFromSimulator(simulator);
                    break;
                case 7:
                    simulator.runSimulation();
                    priority = false;
                    flag = true;
                    System.out.println("Simulation completed.");
                    break;
                case 8:
                    try {
                        // Load data from files
                        ReadFiles.loadItemsFromFile(itemsFile, items);
                        ReadFiles.loadOperationsFromFile(operationsFile, operations);
                        ReadFiles.readBooData(booFile, operations, items, operationItems, subOpsMap, subItemsMap);

                        // Construct and populate the ProductionTree
                        productionTree.buildTree(operationItems, subOpsMap, subItemsMap);

                        // Generate quality checks
                        qualityCheckManager.generateQualityChecks(productionTree);

                        // Write DOT file
                        String dotFile = "production_tree.dot";
                        productionTree.writeDotFile(dotFile);

                        System.out.println("Production tree built, quality checks generated, and DOT file written to: " + dotFile);
                    } catch (Exception e) {
                        System.err.println("Error building production tree, generating quality checks, or creating DOT file: " + e.getMessage());
                        e.printStackTrace();
                    }
                    break;
                case 9:
                    new RunSearch().run();
                    break;

                case 10:
                    // New functionality: Display Material Quantities
                    MaterialQuantityTrackerUI.showMaterialQuantities(); // Call the method from the separate class
                    break;
                case 11:
                    // New functionality: Run Quality Check UI
                    qualityCheckUI.run();
                    break;
                case 12:
                    // New functionality: Update Material Quantities (US12)
                    productionTreeUpdaterUI.run();
                    break;
                case 13:
                    // New functionality: Material Calculator (US13)
                    materialCalculatorUI.run();
                    break;
                case 14:
                    PriorityQueue<ProductionTreeNode> priorityQueue = productionTree.buildPriorityQueueByDepth();

                    System.out.println();
                    System.out.println("Critical Path Operations (in descending order of depth):");
                    while (!priorityQueue.isEmpty()) {
                        ProductionTreeNode node = priorityQueue.poll();
                        if (node.isOperation()) {
                            System.out.println(node.getName() + " (Depth: " + node.getDepth() + ")");
                        }
                    }

                    List<ProductionTreeNode> criticalPath = productionTree.findCriticalPath();

                    System.out.println();
                    System.out.println("Critical Path in Sequence:");
                    for (int i = 0; i < criticalPath.size(); i++) {
                        ProductionTreeNode node = criticalPath.get(i);
                        if (node.isOperation()) {
                            System.out.println((i + 1) + ". " + node.getName());
                        }
                    }
                    break;
                case 15:
                    AVLTree<ProductionTreeNode> avlTree = productionTree.buildAVLTreeByDepth();
                    List<ProductionTreeNode> inOrderNodes = avlTree.inOrderTraversal();
                    if (inOrderNodes != null) {
                        System.out.println("AVLTree created.");
                    }
                    break;
                case 16:
                    System.out.println("Generating BOM (Bill of Materials)...");
                    try {
                        generateDotAndSvgForTree();
                    } catch (Exception e) {
                        System.err.println("Error generating BOM: " + e.getMessage());
                        e.printStackTrace();
                    }
                    break;
                case 17:
                    System.out.println("Create a PERT/CPM Graph");
                    GraphController controller = GraphController.getInstance();
                    new BuildGraphUI(controller, activitiesFile).run();
                    isGraphLoaded = true;
                    break;
                case 18:
                    GraphController detectController = GraphController.getInstance();
                    new DetectDependenciesUI(detectController).run();
                    break;
                case 19:
                    controller = GraphController.getInstance();
                    if (isGraphLoaded) {
                        new BuildGraphUI(controller, activitiesFile).performTopologicalSort();
                    } else {
                        System.out.println("Error: You must first create a PERT/CPM Graph (USEI17) before running this option.");
                    }
                    break;
                case 20:
                    controller = GraphController.getInstance();
                    if(isGraphLoaded) {
                        new CalculateTimesUI(controller).run();
                    }else{
                        System.out.println("Error: You must first create a PERT/CPM Graph (USEI17) before running this option.");
                    }
                    break;
                case 21: // Export Schedule to CSV
                    controller = GraphController.getInstance();
                    if (isGraphLoaded) {
                        try {
                            controller.exportScheduleToCSV("schedule.csv");
                            System.out.println("Schedule exported to schedule.csv successfully.");
                        } catch (IOException e) {
                            System.err.println("Error exporting schedule to CSV: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Error: You must first create a PERT/CPM Graph (USEI17) before running this option.");
                    }
                    break;
                case 22: // Display Duration and Critical Path
                    controller = GraphController.getInstance();
                    if(isGraphLoaded) {
                        new CriticalPathUI(controller).run();
                    }else{
                        System.out.println("Error: You must first create a PERT/CPM Graph (USEI17) before running this option.");
                    }
                    break;
                case 23:
                    controller = GraphController.getInstance();
                    if (isGraphLoaded) {
                        BottleneckUI bottleneckUI = new BottleneckUI(controller);
                        bottleneckUI.displayBottlenecks();
                    } else {
                        System.out.println("Error: You must first create a PERT/CPM Graph (USEI17) before running this option.");
                    }
                    break;
                case 24:
                    controller = GraphController.getInstance();
                    if (isGraphLoaded) {
                        SimulateProjectDelays simulatorDelay = new SimulateProjectDelays(controller);

                        System.out.print("Enter the ID of the activity to delay: ");
                        String activityId = scanner.nextLine();
                        System.out.print("Enter the delay duration: ");
                        int delay = scanner.nextInt();
                        scanner.nextLine();  // Consume newline
                        simulatorDelay.simulateDelay(activityId, delay);  // Example: delay activity with ID "D" by 5 units
                        break;
                    } else {
                        System.out.println("Error: You must first create a PERT/CPM Graph (USEI17) before running this option.");
                    }

                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option, please try again.");

            }
        }
    }
}

