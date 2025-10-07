package Cpccp;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Process {
    private final IntegerProperty processNumber;
    private final IntegerProperty arrivalTime;
    private final IntegerProperty burstTime;
    private final IntegerProperty priority;
    private final IntegerProperty completionTime;
    private final DoubleProperty waitingTime;
    private final DoubleProperty turnaroundTime;

    public Process(int processNumber, int arrivalTime, int burstTime, int priority) {
        this.processNumber = new SimpleIntegerProperty(processNumber);
        this.arrivalTime = new SimpleIntegerProperty(arrivalTime);
        this.burstTime = new SimpleIntegerProperty(burstTime);
        this.priority = new SimpleIntegerProperty(priority);
        this.completionTime = new SimpleIntegerProperty();
        this.waitingTime = new SimpleDoubleProperty();
        this.turnaroundTime = new SimpleDoubleProperty();
    }

    public int getProcessNumber() {
        return processNumber.get();
    }

    public IntegerProperty processNumberProperty() {
        return processNumber;
    }

    public int getArrivalTime() {
        return arrivalTime.get();
    }

    public IntegerProperty arrivalTimeProperty() {
        return arrivalTime;
    }

    public int getBurstTime() {
        return burstTime.get();
    }

    public void setBurstTime(int burstTime) {
        this.burstTime.set(burstTime);
    }

    public IntegerProperty burstTimeProperty() {
        return burstTime;
    }

    public int getPriority() {
        return priority.get();
    }

    public IntegerProperty priorityProperty() {
        return priority;
    }

    public int getCompletionTime() {
        return completionTime.get();
    }

    public void setCompletionTime(int completionTime) {
        this.completionTime.set(completionTime);
    }

    public IntegerProperty completionTimeProperty() {
        return completionTime;
    }

    public double getWaitingTime() {
        return waitingTime.get();
    }

    public void setWaitingTime(double waitingTime) {
        this.waitingTime.set(waitingTime);
    }

    public DoubleProperty waitingTimeProperty() {
        return waitingTime;
    }

    public double getTurnaroundTime() {
        return turnaroundTime.get();
    }

    public void setTurnaroundTime(double turnaroundTime) {
        this.turnaroundTime.set(turnaroundTime);
    }

    public DoubleProperty turnaroundTimeProperty() {
        return turnaroundTime;
    }
}
