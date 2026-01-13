package org.example;

public class Machine {
    private final String idMachine;
    private final String operationName;
    private final int time;  // Time the machine takes to perform an operation
    private int availableTime;  // When the machine will be available again
    private double percentageOfTotal;
    // Constructor
    public Machine(String idMachine, String operationName, int time) {
        this.idMachine = idMachine;
        this.operationName = operationName;
        this.time = time;
        this.availableTime = 0;
        this.percentageOfTotal = 0.0;
    }
    /**
     * fromCSV Complexity: O(1)
     */
    public static Machine fromCSV(String csvLine) {
        String[] fields = csvLine.split(";");
        if (fields.length != 3) {
            throw new IllegalArgumentException("Invalid CSV line format");
        }

        String idMachine = fields[0].trim();
        String operationName = fields[1].trim();
        int time;
        try {
            time = Integer.parseInt(fields[2].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid time value: " + fields[2]);
        }

        return new Machine(idMachine, operationName, time);
    }

    public String getIdMachine() {
        return idMachine;
    }

    public String getOperationName() {
        return operationName;
    }

    public int getTime() {
        return time;
    }

    public int getAvailableTime() {
        return availableTime;
    }
    /**
     * setBusyUntil Complexity: O(1)
     */
    public void setBusyUntil(int busyUntil) {
        this.availableTime = busyUntil;
    }
    /**
     * setPercentageOfTotal Complexity: O(1)
     */
    public void setPercentageOfTotal(double percentageOfTotal) {
        this.percentageOfTotal = percentageOfTotal;
    }
    public double getPercentageOfTotal() {
        return percentageOfTotal;
    }

    @Override
    public String toString() {
        return "Machine{" +
                "idMachine='" + idMachine + '\'' +
                ", operationName='" + operationName + '\'' +
                ", time=" + time +
                ", availableTime=" + availableTime +
                ", percentageOfTotal=" + percentageOfTotal +
                '}';
    }
}