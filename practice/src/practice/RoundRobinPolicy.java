package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Component;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import javax.swing.JOptionPane;

public class RoundRobinPolicy implements Scheduler {
    static final long TIME_QUANTUM = 140L;
    File sourceFile;
    Node head = null;
    Node tail = null;

    RoundRobinPolicy(File var1) {
        this.sourceFile = var1;
    }

    public void enqueue(Job var1) {
        Node var2 = new Node(var1);
        if (this.isEmpty()) {
            this.head = this.tail = var2;
        } else {
            this.tail.next = var2;
            this.tail = this.tail.next;
        }

    }

    public void allocateCPU(Job var1) {
        try {
            BufferedReader var2 = new BufferedReader(new FileReader(this.sourceFile));
            new String();

            while(var2.readLine() != null) {
            }

            String var4 = this.getRemainingProcesses();
        } catch (Exception var5) {
            JOptionPane.showMessageDialog((Component)null, "IO Error");
        }
    }

    public Job dequeue() {
        if (this.isEmpty()) {
            return null;
        } else {
            Job var1 = this.head.job;
            this.head = this.head.next;
            var1.waitTime = System.nanoTime() - var1.startTime;
            return var1;
        }
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public String getRemainingProcesses() {
        Node var1 = this.head;
        String var2 = new String();
        if (this.isEmpty()) {
            return "";
        } else {
            while(var1 != null) {
                var2 = var2 + var1.job.processID + " ";
                var1 = var1.next;
            }

            return var2;
        }
    }

    public Node peek() {
        return this.head;
    }
}
