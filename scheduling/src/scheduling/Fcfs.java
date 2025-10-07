package scheduling;

import java.util.Scanner;

public class Fcfs {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter the number pf process: ");
        n = scanner.nextInt();

        int[] bt = new int[n];
        int[] wt = new int[n];
        int[] tat = new int[n];
        float atat=0,awt=0;
        System.out.println("Enter the process: ");
        for(int i =0; i<n;i++) {
        	bt[i]=scanner.nextInt();
        }

    
        System.out.println("Process\tBrust Time\tWaiting Time\tTurnAround Time: ");
        for (int i =0 ; i<n;i++) {
        	tat[i]=0;
        	wt[i]=0;
            for(int j =0;j<n;j++) {
            	wt[i]=wt[i]+bt[j];  	
            }
            tat[i] = wt[i] + bt[i];
            awt =awt + wt[i];
            atat = atat + tat[i];
            System.out.printf("%d\t%d\t\t%d\t\t%d\n",i,bt[i],wt[i],tat[i]);
        }
        awt = awt/n;
        atat = atat/n;
        System.out.println("Average Waiting Time = " + awt);
        System.out.println("Average Turnaround Time = " + atat);
        scanner.close();
    }
}
