package org.example;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Boo {
    private int opId;
    private String itemId;
    private double itemQtd;
    private List<Map<Operation, Integer>> operationDependencies;
    private List<Map<Item, Double>> materialsDependencies;

    public Boo(int opId, String itemId, double itemQtd,
               List<Map<Operation, Integer>> operationDependencies,
               List<Map<Item, Double>> materialsDependencies) {
        this.opId = opId;
        this.itemId = itemId;
        this.itemQtd = itemQtd;
        this.operationDependencies = operationDependencies;
        this.materialsDependencies = materialsDependencies;
    }

    public int getOpId() {
        return opId;
    }

    public void setOpId(int opId) {
        this.opId = opId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public double getItemQtd() {
        return itemQtd;
    }

    public void setItemQtd(double itemQtd) {
        this.itemQtd = itemQtd;
    }

    public List<Map<Operation, Integer>> getOperationDependencies() {
        return operationDependencies;
    }

    public void setOperationDependencies(List<Map<Operation, Integer>> operationDependencies) {
        this.operationDependencies = operationDependencies;
    }

    public List<Map<Item, Double>> getMaterialsDependencies() {
        return materialsDependencies;
    }

    public void setMaterialsDependencies(List<Map<Item, Double>> materialsDependencies) {
        this.materialsDependencies = materialsDependencies;
    }

    @Override
    public String toString() {
        return "Boo {" +
                " Operação = " + opId +
                ", Item = " + itemId +
                ", Quantidade = " + itemQtd +
                ", Dependência de Operações = " + operationDependencies +
                ", Dependência de materiais = " + materialsDependencies +
                '}';
    }

    // Obtém a operação real associada ao Boo
    public Operation getRealOperation(Boo boo, Controller controller) {
        return controller.getOperations().stream()
                .filter(op -> op.getId() == boo.getOpId())
                .findFirst()
                .orElse(null);
    }

    // Obtém o item real associado ao Boo
    public Item getRealItem(Boo boo, Controller controller) {
        return controller.getMaterials().stream()
                .filter(material -> String.valueOf(material.getId()).equals(boo.getItemId()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Boo boo = (Boo) obj;
        return itemId.equals(boo.itemId) && opId == boo.opId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemId, opId);
    }
}