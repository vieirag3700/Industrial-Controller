package org.example;
import java.util.*;

public class WorkstationManager {

    public int calculateTotalExecutionTime(List<Workstation> workstations) {
        return workstations.stream()
                .mapToInt(Workstation::getTime)
                .sum();
    }
    public List<WorkstationData> getSortedWorkstationData(List<Workstation> workstations) {
        int totalExecutionTime = calculateTotalExecutionTime(workstations);
        List<WorkstationData> results = new ArrayList<>();

        for (Workstation ws : workstations) {
            double percentageOfTotal = (double) ws.getTime() / totalExecutionTime * 100;
            results.add(new WorkstationData(ws.getWorkstationId(), ws.getTime(), percentageOfTotal));
        }

        results.sort(Comparator.comparingDouble(WorkstationData::getPercentageOfTotal));

        return results;
    }

    public void displayWorkstationData(List<WorkstationData> data) {
        System.out.printf("%-15s %-10s %-10s%n", "Workstation ID", "Time", "Percentage");
        for (WorkstationData wd : data) {
            System.out.printf("%-15s %-10d %-10.2f%%%n", wd.getWorkstationId(), wd.getTime(), wd.getPercentageOfTotal());
        }
    }
}
