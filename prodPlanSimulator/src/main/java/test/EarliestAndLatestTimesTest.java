package test;

import org.example.EarliestAndLatestTimes;
import org.example.pertcpm.Activity;
import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class EarliestAndLatestTimesTest {

    private MapGraph<Activity, Void> graph;

    @BeforeEach
    void setUp() {
        graph = new MapGraph<>(true);

        Activity activity1 = new Activity("1", "Start Activity", 5, 100.0);
        Activity activity2 = new Activity("2", "Intermediate Activity", 3, 50.0);
        Activity activity3 = new Activity("3", "Final Activity", 2, 30.0);

        graph.addVertex(activity1);
        graph.addVertex(activity2);
        graph.addVertex(activity3);

        graph.addEdge(activity1, activity2, null);
        graph.addEdge(activity2, activity3, null);
    }

    @Test
    void testCalculateTimes() {
        Map<Activity, EarliestAndLatestTimes.Times> times = EarliestAndLatestTimes.calculateTimes(graph);

        assertNotNull(times);
        assertEquals(3, times.size());

        EarliestAndLatestTimes.Times time1 = times.get(new Activity("1", "Start Activity", 5, 100.0));
        assertEquals(0, time1.getEs());
        assertEquals(5, time1.getEf());
        assertEquals(0, time1.getLs());
        assertEquals(5, time1.getLf());

        EarliestAndLatestTimes.Times time2 = times.get(new Activity("2", "Intermediate Activity", 3, 50.0));
        assertEquals(5, time2.getEs());
        assertEquals(8, time2.getEf());
        assertEquals(5, time2.getLs());
        assertEquals(8, time2.getLf());

        EarliestAndLatestTimes.Times time3 = times.get(new Activity("3", "Final Activity", 2, 30.0));
        assertEquals(8, time3.getEs());
        assertEquals(10, time3.getEf());
        assertEquals(8, time3.getLs());
        assertEquals(10, time3.getLf());
    }

    @Test
    void testIdentifyCriticalPath() {
        Map<Activity, EarliestAndLatestTimes.Times> times = EarliestAndLatestTimes.calculateTimes(graph);
        List<Activity> criticalPath = EarliestAndLatestTimes.identifyCriticalPath(times);

        assertNotNull(criticalPath);
        assertEquals(3, criticalPath.size());
        assertTrue(criticalPath.contains(new Activity("1", "Start Activity", 5, 100.0)));
        assertTrue(criticalPath.contains(new Activity("2", "Intermediate Activity", 3, 50.0)));
        assertTrue(criticalPath.contains(new Activity("3", "Final Activity", 2, 30.0)));
    }

    @Test
    void testGetTotalProjectDuration() {
        Map<Activity, EarliestAndLatestTimes.Times> times = EarliestAndLatestTimes.calculateTimes(graph);
        int totalDuration = EarliestAndLatestTimes.getTotalProjectDuration(times);

        assertEquals(10, totalDuration);
    }
}

