package test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.example.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MachineManagerTest {

    private MachineManager machineManager;

    @BeforeEach
    void setUp() {
        machineManager = new MachineManager();
    }

    @Test
    void testAddMachineOperationTime() {
        machineManager.addMachineOperationTime("M1", 10);
        machineManager.addMachineOperationTime("M1", 20);
        assertEquals(30, machineManager.getTotalExecutionTime());
    }

    @Test
    void testAddMachineOperationTime_NewMachine() {
        machineManager.addMachineOperationTime("M2", 15);
        assertEquals(15, machineManager.getTotalExecutionTime());
    }

    @Test
    void testCalculateMachineData() {
        List<Machine> machines = new ArrayList<>();
        Machine machine1 = new Machine("M1", "Cutting", 10);
        Machine machine2 = new Machine("M2", "Drilling", 15);
        machines.add(machine1);
        machines.add(machine2);

        machineManager.addMachineOperationTime("M1", 10);
        machineManager.addMachineOperationTime("M2", 20);

        machineManager.calculateMachineData(machines);

        assertEquals(33.33, machine1.getPercentageOfTotal(), 0.01);
        assertEquals(66.67, machine2.getPercentageOfTotal(), 0.01);
    }

    @Test
    void testGetSortedMachineData() {
        List<Machine> machines = new ArrayList<>();
        Machine machine1 = new Machine("M1", "Cutting", 10);
        Machine machine2 = new Machine("M2", "Drilling", 15);
        machines.add(machine1);
        machines.add(machine2);

        machineManager.addMachineOperationTime("M1", 10);
        machineManager.addMachineOperationTime("M2", 20);

        List<Machine> sortedMachines = machineManager.getSortedMachineData(machines);

        assertEquals("M1", sortedMachines.get(0).getIdMachine());
        assertEquals("M2", sortedMachines.get(1).getIdMachine());
    }

    @Test
    void testDisplayMachineData() {
        List<Machine> machines = new ArrayList<>();
        Machine machine1 = new Machine("M1", "Cutting", 10);
        Machine machine2 = new Machine("M2", "Drilling", 15);
        machines.add(machine1);
        machines.add(machine2);

        machineManager.addMachineOperationTime("M1", 10);
        machineManager.addMachineOperationTime("M2", 20);

        // This test will require checking the console output
        // You might want to redirect System.out to verify output
        machineManager.displayMachineData(machines);

        // For simplicity, the assertions on the console output are not included.
        // You may consider using a library like System Rules to capture output for assertion.
    }

    @Test
    void testDisplayWorkstationStatistics() {
        List<Machine> machines = new ArrayList<>();
        Machine machine1 = new Machine("M1", "Cutting", 10);
        Machine machine2 = new Machine("M2", "Drilling", 20);
        machines.add(machine1);
        machines.add(machine2);

        machineManager.addMachineOperationTime("M1", 30);
        machineManager.addMachineOperationTime("M2", 20);

        // This test will require checking the console output
        machineManager.displayWorkstationStatistics(machines);

        // Similar to the displayMachineData method, the output verification can be done with a library or manually reviewed.
    }
}
