package practice;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ComputationThread implements Runnable {
    Scheduler policy;
    Thread t;
    Job job;
    JTextField textField;
    JTextArea readyQueue;
    JProgressBar pbar;
    JLabel burstTime;

    ComputationThread(Job var1, Scheduler var2, JTextArea var3, JTextField var4, JProgressBar var5, JLabel var6) {
        this.policy = var2;
        this.t = new Thread(this);
        this.job = var1;
        this.readyQueue = var3;
        this.textField = var4;
        this.pbar = var5;
        this.burstTime = var6;
    }

    public void assignJob(Job var1) {
        this.job = var1;
    }

    public void run() {
        this.policy.allocateCPU(this.job);
        boolean var1 = true;
        int var2;
        int var3;
        int var5;
        if (!CalcSimulation.algo.equals("FCFS") && !CalcSimulation.algo.equals("Priority Scheduling") && !CalcSimulation.algo.equals("Shortest Job First")) {
            if (CalcSimulation.algo.equals("Round Robin")) {
                var2 = this.job.pBarValue;
                var3 = (int)this.job.burstTime;
                this.pbar.setMinimum(0);
                this.pbar.setMaximum(var3);
                int var14 = this.job.lastRemainingBurst;
                var5 = 0;
                String var15 = this.policy.getRemainingProcesses();
                this.readyQueue.setText(var15);

                for(int var7 = var2; var7 < var3; ++var7) {
                    this.pbar.setValue(var7);

                    try {
                        Thread.sleep(50L);
                        if ((long)var5 == 139L && var14 > 0) {
                            this.job.lastRemainingBurst = var14;
                            this.job.pBarValue = var7;
                            this.policy.enqueue(this.job);
                            break;
                        }

                        synchronized(this) {
                            this.textField.setText("");
                            this.textField.setText(this.job.processID);
                        }
                    } catch (InterruptedException var13) {
                    }

                    --var14;
                    this.burstTime.setText(String.valueOf(var14) + "ms");
                    ++var5;
                }

                this.readyQueue.setText(this.policy.getRemainingProcesses());
            }
        } else {
            var2 = 0;
            var3 = (int)this.job.burstTime;
            this.pbar.setMinimum(var2);
            this.pbar.setMaximum(var3);
            this.pbar.setValue(0);
            String var4 = this.policy.getRemainingProcesses();
            this.readyQueue.setText(var4);
            var5 = (int)this.job.burstTime;

            for(int var6 = 0; var6 < var3; ++var6) {
                this.pbar.setValue(var6);

                try {
                    Thread.sleep(50L);
                    synchronized(this) {
                        this.textField.setText("");
                        this.textField.setText(this.job.processID);
                    }
                } catch (InterruptedException var12) {
                }

                --var5;
                this.burstTime.setText(String.valueOf(var5) + "ms");
            }

            if (var1) {
                ++CPUScheduler.statusSum;
                System.out.println(CPUScheduler.statusSum);
            }
        }

        this.job.endTime = System.nanoTime() - this.job.startTime;
    }
}
