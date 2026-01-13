package org.example.pertcpm;

import java.util.Objects;

public class Edge<V, E> {

    final private V vOrig;        // vertex origin
    final private V vDest;        // vertex destination
    private E weight;        // Edge weight

    /**
     * Constructs an Edge with the specified origin vertex, destination vertex, and weight.
     *
     * @param vOrig the origin vertex
     * @param vDest the destination vertex
     * @param weight the weight of the edge
     * @throws RuntimeException if either the origin or destination vertex is null
     */
    public Edge(V vOrig, V vDest, E weight) {
        if ((vOrig == null) || (vDest == null)) throw new RuntimeException("Edge vertices cannot be null!");
        this.vOrig = vOrig;
        this.vDest = vDest;
        this.weight = weight;
    }

    /**
     * Returns the origin vertex of the edge.
     *
     * @return the origin vertex
     */
    public V getVOrig() {
        return vOrig;
    }

    /**
     * Returns the destination vertex of the edge.
     *
     * @return the destination vertex
     */
    public V getVDest() {
        return vDest;
    }

    /**
     * Returns the weight of the edge.
     *
     * @return the weight of the edge
     */
    public E getWeight() {
        return weight;
    }

    /**
     * Sets the weight of the edge.
     *
     * @param weight the new weight of the edge
     */
    public void setWeight(E weight) {
        this.weight = weight;
    }

    /**
     * Returns a string representation of the edge.
     *
     * @return a string representation of the edge
     */
    @Override
    public String toString() {
        return String.format("%s -> %s\nWeight: %s", vOrig, vDest, weight);
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     *
     * @param o the reference object with which to compare
     * @return true if this object is the same as the obj argument, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        @SuppressWarnings("unchecked") Edge<V, E> edge = (Edge<V, E>) o;
        return  vOrig.equals(edge.vOrig) &&
                vDest.equals(edge.vDest);
    }

    /**
     * Returns a hash code value for the object.
     *
     * @return a hash code value for this object
     */
    @Override
    public int hashCode() {
        return Objects.hash(vOrig, vDest);
    }
}