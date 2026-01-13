package org.example.pertcpm;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Activity {
    private String id;
    private String description;
    public int duration;
    private double totalCost;

    // Additional fields for PERT/CPM analysis
    private int es; // Earliest Start
    private int ef; // Earliest Finish
    private int ls; // Latest Start
    private int lf; // Latest Finish
    private int slack; // Slack time
    public List<Activity> successors; // Successor activities

    /**
     * Constructs an Activity with the specified id, description, duration, and total cost.
     *
     * @param id the unique identifier of the activity
     * @param description a brief description of the activity
     * @param duration the duration of the activity in some unit of time
     * @param totalCost the total cost associated with the activity
     */
    public Activity(String id, String description, int duration, double totalCost) {
        this.id = id;
        this.description = description;
        this.duration = duration;
        this.totalCost = totalCost;
        this.es = 0;
        this.ef = 0;
        this.ls = Integer.MAX_VALUE;
        this.lf = Integer.MAX_VALUE;
        this.slack = 0;
        this.successors = new ArrayList<>();
    }

    /**
     * Returns the unique identifier of the activity.
     *
     * @return the id of the activity
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the total cost associated with the activity.
     *
     * @return the total cost of the activity
     */
    public double getTotalCost() {
        return totalCost;
    }

    /**
     * Returns a brief description of the activity.
     *
     * @return the description of the activity
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the duration of the activity.
     *
     * @return the duration of the activity
     */
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {this.duration = duration;}

    /**
     * Returns the earliest start time.
     *
     * @return the earliest start time
     */
    public int getEs() {
        return es;
    }

    /**
     * Sets the earliest start time.
     *
     * @param es the earliest start time to set
     */
    public void setEs(int es) {
        this.es = es;
    }

    /**
     * Returns the earliest finish time.
     *
     * @return the earliest finish time
     */
    public int getEf() {
        return ef;
    }

    /**
     * Sets the earliest finish time.
     *
     * @param ef the earliest finish time to set
     */
    public void setEf(int ef) {
        this.ef = ef;
    }

    /**
     * Returns the latest start time.
     *
     * @return the latest start time
     */
    public int getLs() {
        return ls;
    }

    /**
     * Sets the latest start time.
     *
     * @param ls the latest start time to set
     */
    public void setLs(int ls) {
        this.ls = ls;
    }

    /**
     * Returns the latest finish time.
     *
     * @return the latest finish time
     */
    public int getLf() {
        return lf;
    }

    /**
     * Sets the latest finish time.
     *
     * @param lf the latest finish time to set
     */
    public void setLf(int lf) {
        this.lf = lf;
    }

    /**
     * Returns the slack time.
     *
     * @return the slack time
     */
    public int getSlack() {
        return slack;
    }

    /**
     * Sets the slack time.
     *
     * @param slack the slack time to set
     */
    public void setSlack(int slack) {
        this.slack = slack;
    }

    /**
     * Returns the list of successor activities.
     *
     * @return the successors of the activity
     */
    public List<Activity> getSuccessors() {
        return successors;
    }

    /**
     * Adds a successor activity.
     *
     * @param successor the successor activity to add
     */
    public void addSuccessor(Activity successor) {
        this.successors.add(successor);
    }

    /**
     * Checks if the activity is valid. An activity is considered valid if it has a non-null,
     * non-empty id and a positive duration.
     *
     * @return true if the activity is valid, false otherwise
     */
    public boolean isValid() {
        return id != null && !id.isEmpty() && duration > 0;
    }

    /**
     * Returns a string representation of the activity.
     *
     * @return a string representation of the activity
     */
    @Override
    public String toString() {
        return String.format("Activity[ID=%s, Description=%s, Duration=%d, TotalCost=%.2f, ES=%d, EF=%d, LS=%d, LF=%d, Slack=%d]",
                id, description, duration, totalCost, es, ef, ls, lf, slack);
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
        Activity activity = (Activity) o;
        return duration == activity.duration &&
                Double.compare(activity.totalCost, totalCost) == 0 &&
                Objects.equals(id, activity.id) &&
                Objects.equals(description, activity.description);
    }

    /**
     * Returns a hash code value for the object.
     *
     * @return a hash code value for this object
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, description, duration, totalCost);
    }


}
