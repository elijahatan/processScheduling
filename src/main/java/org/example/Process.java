package org.example;
public class Process {
    public String name;
    public int burst;
    public int arrival;
    public int priority;
    public int start;
    public int finish;
    public int waiting;
    public int turnaround;

    public Process(String name, int burst, int arrival, int priority) {
        this.name = name;
        this.burst = burst;
        this.arrival = arrival;
        this.priority = priority;
    }
    public Process copy() {
        return new Process(name, burst, arrival, priority);
    }
}