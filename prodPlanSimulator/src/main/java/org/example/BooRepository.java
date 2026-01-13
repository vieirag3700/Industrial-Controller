// BooRepository.java
package org.example;

import org.example.Boo;

import java.util.ArrayList;
import java.util.List;

/**
 * A classe BOORepository é responsável por armazenar e gerenciar uma lista de objetos Boo.
 * Ela oferece métodos para adicionar Boo à lista e recuperar todos os Boo armazenados.
 */
public class BooRepository {

    private final List<Boo> boos = new ArrayList<>(); // Lista que armazena os objetos Boo

    /**
     * Adiciona um Boo à lista de Boo's.
     *
     * @param boo O objeto Boo a ser adicionado.
     */
    public void addBoo(Boo boo) {
        boos.add(boo);
    }

    /**
     * Obtém uma nova lista contendo todos os Boo's armazenados.
     *
     * @return Uma lista contendo todos os Boo's.
     */
    public List<Boo> getBoos() {
        return new ArrayList<>(boos); // Retorna uma cópia da lista para evitar modificações externas
    }

    /**
     * Retorna a Boo associada a uma operação específica, identificada pelo seu ‘ID’.
     *
     * @param id O ‘ID’ da operação que se deseja buscar na lista de Boos.
     * @return A Boo associada à operação com o ‘ID’ fornecido, ou {@code null} se não houver Boo correspondente.
     */
    public Boo getBooByOperation(int id) {
        for (Boo boo : boos) {
            if (boo.getOpId() == id) {
                return boo;
            }
        }
        return null;
    }
}