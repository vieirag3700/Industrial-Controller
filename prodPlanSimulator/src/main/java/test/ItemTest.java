package test;

import org.example.Item;
import org.example.ItemOld;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    @Test
    void testConstructorAndGetters() {
        // Arrange
        Item item = new Item(1, "Item1");

        // Assert
        assertEquals(1, item.getId(), "ID should be 1");
        assertEquals("Item1", item.getName(), "Name should be 'Item1'");
    }

    @Test
    void testSetters() {
        // Arrange
        Item item = new Item(1, "Item1");

        // Act
        item.setId(2);
        item.setName("Updated Item");

        // Assert
        assertEquals(2, item.getId(), "ID should be updated to 2");
        assertEquals("Updated Item", item.getName(), "Name should be updated to 'Updated Item'");
    }

    @Test
    void testEqualsAndHashCode() {
        // Arrange
        Item item1 = new Item(1, "Item1");
        Item item2 = new Item(1, "Item1");
        Item item3 = new Item(2, "Item2");

        // Assert equals
        assertTrue(item1.equals(item2), "Items with the same ID should be equal");
        assertFalse(item1.equals(item3), "Items with different IDs should not be equal");

        // Assert hashCode
        assertEquals(item1.hashCode(), item2.hashCode(), "Items with the same ID should have the same hashCode");
        assertNotEquals(item1.hashCode(), item3.hashCode(), "Items with different IDs should have different hashCodes");
    }

    @Test
    void testToString() {
        // Arrange
        Item item = new Item(1, "Item1");

        // Assert
        assertEquals("Item ID: 1 (Item1)", item.toString(), "toString should return the correct format");
    }
}
