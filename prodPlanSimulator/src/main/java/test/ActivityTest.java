package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.pertcpm.Activity;

import java.util.List;

class ActivityTest {


    @Test
    void testConstructorAndGetters() {
        Activity activity = new Activity("A1", "Start activity", 5, 100.0);

        assertEquals("A1", activity.getId());
        assertEquals("Start activity", activity.getDescription());
        assertEquals(5, activity.getDuration());
        assertEquals(100.0, activity.getTotalCost(), 0.01);
        assertEquals(0, activity.getEs());
        assertEquals(0, activity.getEf());
        assertEquals(Integer.MAX_VALUE, activity.getLs());
        assertEquals(Integer.MAX_VALUE, activity.getLf());
        assertEquals(0, activity.getSlack());
        assertTrue(activity.getSuccessors().isEmpty());
    }

    @Test
    void testSetters() {
        Activity activity = new Activity("A2", "Test activity", 10, 200.0);

        activity.setDuration(15);
        activity.setEs(2);
        activity.setEf(17);
        activity.setLs(20);
        activity.setLf(35);
        activity.setSlack(5);

        assertEquals(15, activity.getDuration());
        assertEquals(2, activity.getEs());
        assertEquals(17, activity.getEf());
        assertEquals(20, activity.getLs());
        assertEquals(35, activity.getLf());
        assertEquals(5, activity.getSlack());
    }

    @Test
    void testAddSuccessor() {
        Activity activity1 = new Activity("A1", "Start activity", 5, 100.0);
        Activity activity2 = new Activity("A2", "Next activity", 3, 50.0);

        activity1.addSuccessor(activity2);

        List<Activity> successors = activity1.getSuccessors();
        assertEquals(1, successors.size());
        assertTrue(successors.contains(activity2));
    }

    @Test
    void testIsValid() {
        Activity validActivity = new Activity("A1", "Valid activity", 5, 100.0);
        Activity invalidActivity1 = new Activity(null, "Invalid activity", 5, 100.0);
        Activity invalidActivity2 = new Activity("", "Invalid activity", 5, 100.0);
        Activity invalidActivity3 = new Activity("A3", "Invalid activity", -1, 100.0);

        assertTrue(validActivity.isValid());
        assertFalse(invalidActivity1.isValid());
        assertFalse(invalidActivity2.isValid());
        assertFalse(invalidActivity3.isValid());
    }

    @Test
    void testEqualsAndHashCode() {
        Activity activity1 = new Activity("A1", "Activity", 5, 100.0);
        Activity activity2 = new Activity("A1", "Activity", 5, 100.0);
        Activity activity3 = new Activity("A2", "Different activity", 5, 100.0);

        assertEquals(activity1, activity2);
        assertNotEquals(activity1, activity3);
        assertEquals(activity1.hashCode(), activity2.hashCode());
        assertNotEquals(activity1.hashCode(), activity3.hashCode());
    }

    @Test
    void testToString() {
        Activity activity = new Activity("A1", "Test activity", 5, 100.0);
        activity.setEs(0);
        activity.setEf(5);
        activity.setLs(10);
        activity.setLf(15);
        activity.setSlack(5);

        String expected = "Activity[ID=A1, Description=Test activity, Duration=5, TotalCost=100,00, ES=0, EF=5, LS=10, LF=15, Slack=5]";
        assertEquals(expected, activity.toString());
    }
}

