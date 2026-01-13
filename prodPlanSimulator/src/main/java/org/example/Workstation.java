package org.example;
import java.util.*;

class Workstation {
    String workstationId; // ID da estação de trabalho
    String operationName; // Nome da operação realizada pela estação
    int time; // Tempo de execução da operação

    public Workstation(String workstationId, String operationName, int time) {
        this.workstationId = workstationId;
        this.operationName = operationName;
        this.time = time;
    }

    public String getWorkstationId() {
        return workstationId;
    }

    public int getTime() {
        return time;
    }

}