package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import javax.swing.JLabel;
import javax.swing.JProgressBar;

public class Job {
    long burstTime;
    long arrivalTime;
    String processID;
    long startTime;
    long endTime;
    long waitTime;
    JProgressBar progressBar;
    JLabel burstTimeLabel;
    int lastRemainingBurst;
    JLabel waitTimeLabel;
    int pBarValue = 0;
    int priority;

    public Job(String var1, long var2, long var4, long var6) {
        this.processID = var1;
        this.arrivalTime = var2;
        this.burstTime = var4;
        this.startTime = var6;
        this.lastRemainingBurst = (int)var4;
    }
}
