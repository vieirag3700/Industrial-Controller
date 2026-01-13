package org.example;

public class WorkstationData {

    private String workstationId;
    private int time;
    private double percentageOfTotal;

    public WorkstationData(String workstationId, int time, double percentageOfTotal) {
        this.workstationId = workstationId;
        this.time = time;
        this.percentageOfTotal = percentageOfTotal;
    }

    public String getWorkstationId() {
        return workstationId;
    }

    public int getTime() {
        return time;
    }

    public double getPercentageOfTotal() {
        return percentageOfTotal;
    }

}
