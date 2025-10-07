package scheduling;

import java.util.Scanner;

public class FcfsAt {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.print("Enter the Number of processes: ");
        n = scanner.nextInt();

        int[] bt = new int[n];
        int[] at = new int[n];
        int[] wt = new int[n];
        int[] tat = new int[n];
        float awt = 0, atat = 0;

        System.out.println("Enter the Burst Time and Arrival Time:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Process %d:\nBurst Time: ", i + 1);
            bt[i] = scanner.nextInt();
            System.out.print("Arrival Time: ");
            at[i] = scanner.nextInt();
        }

        // Sorting processes based on Arrival Time
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (at[j] > at[j + 1]) {
                    int temp = at[j];//arival time
                    at[j] = at[j + 1];
                    at[j + 1] = temp;
                    temp = bt[j];//brust time
                    bt[j] = bt[j + 1];
                    bt[j + 1] = temp;
                }

        System.out.println("Process\tBurst Time\tArrival Time\tWaiting Time\tTurnaround Time");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++)
                wt[i] += bt[j];
            tat[i] = wt[i] + bt[i];
            awt += wt[i];
            atat += tat[i];
            System.out.printf("%d\t%d\t\t%d\t\t%d\t\t%d\n", i + 1, bt[i], at[i], wt[i], tat[i]);
        }

        awt /= n;
        atat /= n;

        System.out.printf("Average Waiting Time = %f\n", awt);
        System.out.printf("Average Turnaround Time = %f\n", atat);

        scanner.close();
    }
}
