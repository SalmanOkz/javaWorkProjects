package triangles;

import java.util.Scanner;

public class MemoryAllocation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input total memory size
        System.out.print("Enter the total memory size: ");
        int totalMemory = scanner.nextInt();

        // Input the number of processes
        System.out.print("Enter the number of processes: ");
        int numProcesses = scanner.nextInt();

        int[] processes = new int[numProcesses];

        // Input process sizes
        for (int i = 0; i < numProcesses; i++) {
            System.out.print("Enter size of process " + (i + 1) + ": ");
            processes[i] = scanner.nextInt();
        }

        // Perform memory allocation using different strategies
        System.out.println("\nMemory Allocation Strategies:");
        System.out.println("1. First Fit");
        System.out.println("2. Next Fit");
        System.out.println("3. Best Fit");
        System.out.println("4. Worst Fit");

        System.out.print("Enter your choice (1-4): ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                firstFit(totalMemory, processes);
                break;
            case 2:
                nextFit(totalMemory, processes);
                break;
            case 3:
                bestFit(totalMemory, processes);
                break;
            case 4:
                worstFit(totalMemory, processes);
                break;
            default:
                System.out.println("Invalid choice. Please enter a number between 1 and 4.");
        }

        scanner.close();
    }

    private static void firstFit(int totalMemory, int[] processes) {
        int[] memory = new int[totalMemory];
        allocateMemory(memory, processes, "First Fit");
    }

    private static void nextFit(int totalMemory, int[] processes) {
        int[] memory = new int[totalMemory];
        int lastAllocationEnd = 0;
        for (int processSize : processes) {
            int startIndex = -1;
            for (int i = lastAllocationEnd; i < totalMemory; i++) {
                if (memory[i] == 0 && startIndex == -1) {
                    startIndex = i;
                }
                if (i - startIndex + 1 == processSize) {
                    allocate(memory, startIndex, i, processSize);
                    lastAllocationEnd = i + 1;
                    break;
                }
            }
        }
        printMemoryAllocation(memory, "Next Fit");
    }

    private static void bestFit(int totalMemory, int[] processes) {
        int[] memory = new int[totalMemory];
        allocateMemory(memory, processes, "Best Fit");
    }

    private static void worstFit(int totalMemory, int[] processes) {
        int[] memory = new int[totalMemory];
        allocateMemory(memory, processes, "Worst Fit");
    }

    private static void allocateMemory(int[] memory, int[] processes, String strategy) {
        int startIndex, endIndex;

        for (int processSize : processes) {
            startIndex = -1;
            endIndex = -1;

            for (int i = 0; i < memory.length; i++) {
                if (memory[i] == 0 && startIndex == -1) {
                    startIndex = i;
                } else if ((memory[i] != 0 || i == memory.length - 1) && startIndex != -1) {
                    endIndex = (i == memory.length - 1 && memory[i] == 0) ? i : i - 1;

                    if (endIndex - startIndex + 1 >= processSize) {
                        allocate(memory, startIndex, endIndex, processSize);
                        break;
                    } else {
                        startIndex = -1;
                    }
                }
            }
        }

        printMemoryAllocation(memory, strategy);
    }

    private static void allocate(int[] memory, int startIndex, int endIndex, int processSize) {
        for (int i = startIndex; i <= endIndex; i++) {
            memory[i] = processSize;
        }
    }

    private static void printMemoryAllocation(int[] memory, String strategy) {
        System.out.println("\nMemory Allocation using " + strategy + ":");
        for (int i = 0; i < memory.length; i++) {
            System.out.print(memory[i] + " ");
        }
        System.out.println("\n");
    }
}
