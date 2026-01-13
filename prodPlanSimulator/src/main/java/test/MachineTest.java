package test;

import org.junit.jupiter.api.Test;
import org.example.*;
import static org.junit.jupiter.api.Assertions.*;

class MachineTest {

    @Test
    void testConstructorAndGetters() {
        Machine machine = new Machine("M1", "Cutting", 10);
        assertEquals("M1", machine.getIdMachine());
        assertEquals("Cutting", machine.getOperationName());
        assertEquals(10, machine.getTime());
        assertEquals(0, machine.getAvailableTime());
        assertEquals(0.0, machine.getPercentageOfTotal());
    }

    @Test
    void testFromCSV_ValidInput() {
        String csvLine = "M1; Cutting; 10";
        Machine machine = Machine.fromCSV(csvLine);
        assertEquals("M1", machine.getIdMachine());
        assertEquals("Cutting", machine.getOperationName());
        assertEquals(10, machine.getTime());
    }

    @Test
    void testFromCSV_InvalidFormat() {
        String csvLine = "M1; Cutting"; // Invalid format
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Machine.fromCSV(csvLine);
        });
        assertEquals("Invalid CSV line format", exception.getMessage());
    }

    @Test
    void testFromCSV_InvalidTime() {
        String csvLine = "M1; Cutting; not_a_number"; // Invalid time
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Machine.fromCSV(csvLine);
        });
        assertTrue(exception.getMessage().contains("Invalid time value"));
    }

    @Test
    void testSetBusyUntil() {
        Machine machine = new Machine("M1", "Cutting", 10);
        machine.setBusyUntil(20);
        assertEquals(20, machine.getAvailableTime());
    }

    @Test
    void testSetPercentageOfTotal() {
        Machine machine = new Machine("M1", "Cutting", 10);
        machine.setPercentageOfTotal(25.0);
        assertEquals(25.0, machine.getPercentageOfTotal());
    }

    @Test
    void testToString() {
        Machine machine = new Machine("M1", "Cutting", 10);
        machine.setBusyUntil(15);
        machine.setPercentageOfTotal(30.0);
        String expected = "Machine{idMachine='M1', operationName='Cutting', time=10, availableTime=15, percentageOfTotal=30.0}";
        assertEquals(expected, machine.toString());
    }
}
