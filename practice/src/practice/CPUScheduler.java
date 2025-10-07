package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Color;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class CPUScheduler extends Thread {
    Job[] jobBatch;
    Scheduler policy;
    JTextArea textArea;
    JTextField textField;
    JProgressBar[] pbars;
    JLabel[] burstTimes;
    ComputationThread[] myThreads;
    JLabel[] waitingTimes;
    JLabel[] priorities;
    static int statusSum = 0;

    public CPUScheduler(Job[] var1, Scheduler var2, JTextArea var3, JTextField var4, JProgressBar[] var5, JLabel[] var6, JLabel[] var7, JLabel[] var8) {
        this.myThreads = new ComputationThread[SchedulingGUI.NUM_OF_PROCESSES];
        this.jobBatch = var1;
        this.policy = var2;
        this.textArea = var3;
        this.textField = var4;
        this.pbars = var5;
        this.burstTimes = var6;
        this.waitingTimes = var7;
        this.priorities = var8;
    }

    public void run() {
        int var2;
        long var5;
        int var17;
        long var23;
        if (CalcSimulation.algo.equals("FCFS")) {
            for(var2 = 0; var2 < this.jobBatch.length; ++var2) {
                Job var1 = this.jobBatch[var2];
                this.policy.enqueue(var1);
            }

            for(var2 = 0; !this.policy.isEmpty(); ++var2) {
                JProgressBar var3 = this.pbars[var2];
                JLabel var4 = this.burstTimes[var2];
                var5 = this.policy.peek().job.arrivalTime;

                try {
                    Thread.sleep(var5);
                } catch (Exception var15) {
                }

                Job var7 = this.policy.dequeue();
                int var8 = (int)TimeUnit.NANOSECONDS.toSeconds(var7.waitTime);
                this.waitingTimes[var2].setText(String.valueOf(var8) + "s");
                this.myThreads[var2] = new ComputationThread(var7, this.policy, this.textArea, this.textField, var3, var4);
                this.myThreads[var2].t.start();
            }
        } else {
            long var21;
            Job var25;
            int var28;
            if (CalcSimulation.algo.equals("Round Robin")) {
                for(var17 = 0; var17 < this.jobBatch.length; ++var17) {
                    this.jobBatch[var17].progressBar = this.pbars[var17];
                    this.jobBatch[var17].burstTimeLabel = this.burstTimes[var17];
                    this.jobBatch[var17].waitTimeLabel = this.waitingTimes[var17];
                    this.policy.enqueue(this.jobBatch[var17]);
                }

                boolean var18 = false;

                while(!this.policy.isEmpty()) {
                    var21 = this.policy.peek().job.arrivalTime;

                    try {
                        Thread.sleep(var21);
                    } catch (Exception var14) {
                    }

                    var25 = this.policy.dequeue();
                    var28 = (int)TimeUnit.NANOSECONDS.toSeconds(var25.waitTime);
                    var25.waitTimeLabel.setText(String.valueOf(var28) + "s");
                    this.myThreads[0] = new ComputationThread(var25, this.policy, this.textArea, this.textField, var25.progressBar, var25.burstTimeLabel);
                    this.myThreads[0].t.start();

                    try {
                        this.myThreads[0].t.join();
                    } catch (Exception var13) {
                    }
                }

                for(var2 = 1; var2 < this.myThreads.length; ++var2) {
                    this.myThreads[var2] = new ComputationThread((Job)null, (Scheduler)null, (JTextArea)null, (JTextField)null, (JProgressBar)null, (JLabel)null);
                }
            } else {
                MaxPriorityQueue var19;
                int var20;
                if (CalcSimulation.algo.equals("Priority Scheduling")) {
                    var19 = new MaxPriorityQueue();
                    MaxPriorityQueue var24 = new MaxPriorityQueue();

                    for(var20 = 0; var20 < this.jobBatch.length; ++var20) {
                        int var26 = (new Random()).nextInt(10) + 1;
                        JProgressBar var29 = this.pbars[var20];
                        JLabel var6 = this.burstTimes[var20];
                        this.jobBatch[var20].progressBar = var29;
                        this.jobBatch[var20].burstTimeLabel = var6;
                        this.jobBatch[var20].priority = var26;
                        this.jobBatch[var20].waitTimeLabel = this.waitingTimes[var20];
                        this.priorities[var20].setText(String.valueOf(this.jobBatch[var20].priority));
                        var19.insert(this.jobBatch[var20]);
                        var24.insert(this.jobBatch[var20]);
                    }

                    while(!var24.isEmpty()) {
                        this.policy.enqueue(var24.extractMax());
                    }

                    while(!var19.isEmpty()) {
                        var23 = var19.getMax().arrivalTime;

                        try {
                            Thread.sleep(var23);
                        } catch (Exception var12) {
                        }

                        Job var30 = var19.extractMax();
                        this.policy.dequeue();
                        var30.waitTime = System.nanoTime() - var30.startTime;
                        int var32 = (int)TimeUnit.NANOSECONDS.toSeconds(var30.waitTime);
                        var30.waitTimeLabel.setText(String.valueOf(var32) + "s");
                        ComputationThread var34 = new ComputationThread(var30, this.policy, this.textArea, this.textField, var30.progressBar, var30.burstTimeLabel);
                        var34.t.start();

                        try {
                            var34.t.join();
                        } catch (InterruptedException var11) {
                        }
                    }
                } else {
                    var19 = new MaxPriorityQueue();

                    for(var2 = 0; var2 < this.jobBatch.length; ++var2) {
                        var20 = (int)this.jobBatch[var2].burstTime;
                        JProgressBar var27 = this.pbars[var2];
                        JLabel var31 = this.burstTimes[var2];
                        this.jobBatch[var2].progressBar = var27;
                        this.jobBatch[var2].burstTimeLabel = var31;
                        this.jobBatch[var2].priority = var20;
                        this.jobBatch[var2].waitTimeLabel = this.waitingTimes[var2];
                        this.priorities[var2].setText(String.valueOf(this.jobBatch[var2].priority));
                        var19.insert(this.jobBatch[var2]);
                    }

                    while(!var19.isEmpty()) {
                        this.policy.enqueue(var19.extractMax());
                    }

                    while(!this.policy.isEmpty()) {
                        var21 = this.policy.peek().job.arrivalTime;

                        try {
                            Thread.sleep(var21);
                        } catch (Exception var10) {
                        }

                        var25 = this.policy.dequeue();
                        var25.waitTime = System.nanoTime() - var25.startTime;
                        var28 = (int)TimeUnit.NANOSECONDS.toSeconds(var25.waitTime);
                        var25.waitTimeLabel.setText(String.valueOf(var28) + "s");
                        ComputationThread var33 = new ComputationThread(var25, this.policy, this.textArea, this.textField, var25.progressBar, var25.burstTimeLabel);
                        var33.t.start();

                        try {
                            var33.t.join();
                        } catch (InterruptedException var9) {
                        }
                    }
                }
            }
        }

        System.out.println("GOT OUT");
        if (!CalcSimulation.algo.equals("Priority Scheduling") && !CalcSimulation.algo.equals("Shortest Job First")) {
            try {
                for(var17 = 0; var17 < this.myThreads.length; ++var17) {
                    this.myThreads[var17].t.join();
                }
            } catch (InterruptedException var16) {
            }
        }

        this.textField.setText("Idle");
        this.textField.setForeground(Color.red);
        long var22 = 0L;
        var23 = 0L;
        var5 = 0L;

        for(int var35 = 0; var35 < this.jobBatch.length; ++var35) {
            var22 += this.jobBatch[var35].waitTime;
            var23 += this.jobBatch[var35].endTime;
        }

        var22 /= (long)this.jobBatch.length;
        var22 = TimeUnit.NANOSECONDS.toSeconds(var22);
        CalcSimulation.avgWaitField.setText(String.valueOf(var22) + "s");
        var23 = TimeUnit.NANOSECONDS.toSeconds(var23 / (long)this.jobBatch.length);
        CalcSimulation.avgServeField.setText(String.valueOf(var23) + "s");
        var5 = System.nanoTime() - CalcSimulation.STRTTIME;
        var5 = TimeUnit.NANOSECONDS.toSeconds(var5);
        CalcSimulation.totalExecField.setText(String.valueOf(var5) + "s");
    }
}
