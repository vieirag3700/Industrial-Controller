package test;

import org.example.Operation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OperationTest {

    @Test
    void testConstructorAndGetters() {
        // Arrange
        Operation operation = new Operation(1, "Operation1");

        // Assert
        assertEquals(1, operation.getId(), "ID should be 1");
        assertEquals("Operation1", operation.getName(), "Name should be 'Operation1'");
    }

    @Test
    void testSetters() {
        // Arrange
        Operation operation = new Operation(1, "Operation1");

        // Act
        operation.setId(2);
        operation.setName("Updated Operation");

        // Assert
        assertEquals(2, operation.getId(), "ID should be updated to 2");
        assertEquals("Updated Operation", operation.getName(), "Name should be updated to 'Updated Operation'");
    }

    @Test
    void testEqualsAndHashCode() {
        // Arrange
        Operation op1 = new Operation(1, "Operation1");
        Operation op2 = new Operation(1, "Operation1");
        Operation op3 = new Operation(2, "Operation2");

        // Assert equals
        assertTrue(op1.equals(op2), "Operations with the same ID should be equal");
        assertFalse(op1.equals(op3), "Operations with different IDs should not be equal");

        // Assert hashCode
        assertEquals(op1.hashCode(), op2.hashCode(), "Operations with the same ID should have the same hashCode");
        assertNotEquals(op1.hashCode(), op3.hashCode(), "Operations with different IDs should have different hashCodes");
    }

    @Test
    void testToString() {
        // Arrange
        Operation operation = new Operation(1, "Operation1");

        // Assert
        assertEquals("Operation ID: 1 (Operation1)", operation.toString(), "toString should return the correct format");
    }
}

