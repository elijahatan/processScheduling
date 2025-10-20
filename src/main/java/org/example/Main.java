package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Process> base = List.of(
                new Process("P1", 2, 0, 2),
                new Process("P2", 1, 0, 1),
                new Process("P3", 8, 0, 4),
                new Process("P4", 4, 0, 2),
                new Process("P5", 5, 0, 3));
        display("FCFS", orderFCFS(base));
        display("SJF", orderSJF(base));
    }

    private static List<Process> orderFCFS(List<Process> base) {
        List<Process> q = new ArrayList<>();
        for (Process p : base) q.add(p.copy());
        return q;
    }
    private static List<Process> orderSJF(List<Process> base) {
        List<Process> q = new ArrayList<>();
        for (Process p : base) q.add(p.copy());
        q.sort(Comparator.comparingInt(p -> p.burst));
        return q;
    }

    static void display(String title, List<Process> scheduledOrder) {
        int time = 0;
        double totalWaiting = 0;
        System.out.println(title);
        System.out.println("PID\tBurst\tStart\tFinish\tTurnaround\tWaiting");

        for (Process p : scheduledOrder) {
            p.start = time;
            p.finish = p.start + p.burst;
            p.waiting = p.start - p.arrival;
            p.turnaround = p.finish - p.arrival;
            System.out.println(p.name + "\t" +
                            p.burst + "\t" +
                            p.start + "\t" +
                            p.finish + "\t" +
                            p.turnaround + "\t\t" +
                            p.waiting);
            totalWaiting += p.waiting;
            time = p.finish;
        }

        System.out.println("Average waiting time: " + totalWaiting /scheduledOrder.size() + " ms" );
        System.out.println("Gantt Chart: ");
        for (Process p : scheduledOrder) {
            System.out.print("| " + p.name + " (" + p.start + "→" + p.finish + ") ");
        }
        System.out.println("|");
    }
}
