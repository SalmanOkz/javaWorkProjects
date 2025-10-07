package application;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Pair;
import javafx.scene.text.Text;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class CPUSchedulingVisualizer extends Application {

    private Stage primaryStage;
    private Scene menuScene;
    private Scene schedulingScene;
    private Button backButton;
    private BarChart<String, Number> barChart;
    private TextArea outputTextArea;
    private TextArea stepsTextArea;
    private VBox inputBox;
    private VBox schedulingRoot;
    private GanttChart ganttChart;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        createMenuScene();
        createSchedulingScene();

        primaryStage.setTitle("CPU Scheduling Visualizer");
        primaryStage.setScene(menuScene);
        primaryStage.show();
    }

    private void createMenuScene() {
        VBox menuRoot = new VBox();
        menuRoot.setStyle("-fx-background-color: rgb(2, 5, 55); -fx-font-size: 16px; -fx-text-fill: white;");
        menuRoot.setAlignment(Pos.CENTER);

        VBox algorithmBox = createAlgorithmBox();
        stepsTextArea = new TextArea();  // Initialize stepsTextArea here
        outputTextArea = new TextArea();

        Button startSchedulingButton = new Button("Start CpuS");
        startSchedulingButton.setStyle("-fx-font-size: 24px; -fx-background-color: #000000; -fx-text-fill: white;");
        startSchedulingButton.setPrefWidth(200);
        startSchedulingButton.setPrefHeight(60);

        startSchedulingButton.setOnAction(event -> {
            // Switch to the scheduling scene
            primaryStage.setScene(schedulingScene);
        });

        menuRoot.getChildren().addAll(algorithmBox, startSchedulingButton);
        menuScene = new Scene(menuRoot, 800, 600);
    }

    private VBox createAlgorithmBox() {
        ComboBox<String> schedulingAlgorithmsComboBox = new ComboBox<>();
        schedulingAlgorithmsComboBox.getItems().addAll(
                "First-Come, First-Served (FCFS)",
                "Shortest Job First (SJF)",
                "Round Robin",
                "Priority"
        );
        schedulingAlgorithmsComboBox.setValue("First-Come, First-Served (FCFS)");
        schedulingAlgorithmsComboBox.setStyle("-fx-font-size: 20px; -fx-background-color: #000000; -fx-text-fill: white;");
        schedulingAlgorithmsComboBox.setPrefWidth(400);

        VBox algorithmBox = new VBox();
        Label schedulingAlgorithmLabel = new Label("SCHEDULING ALGORITHM:  ");
        schedulingAlgorithmLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold; text-transform: uppercase;");
        algorithmBox.getChildren().addAll(schedulingAlgorithmLabel, schedulingAlgorithmsComboBox);
        algorithmBox.setAlignment(Pos.TOP_LEFT);
        algorithmBox.setStyle("-fx-padding: 10;");

        return algorithmBox;
    }

    private void createSchedulingScene() {
        schedulingRoot = new VBox();
        schedulingRoot.setStyle("-fx-background-color: rgb(2, 5, 55); -fx-font-size: 16px; -fx-text-fill: white;");

        VBox buttonBox = createButtonBox();

        Button scheduleButton = new Button("Schedule Processes");
        scheduleButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        scheduleButton.setOnAction(event -> {
            String inputText = getInputText();
            System.out.println("Input Text: " + inputText);

            int[] processes = processInput(inputText);
            System.out.println("Processes: " + Arrays.toString(processes));

            String selectedAlgorithm = getSelectedAlgorithm();
            System.out.println("Selected Algorithm: " + selectedAlgorithm);

            runSchedulingAlgorithmWithSteps(processes, selectedAlgorithm);
        });

        // Assuming 'backButton' is a class variable
        backButton = new Button("Back");
        backButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        backButton.setOnAction(event -> {
            // Switch back to the menu scene
            primaryStage.setScene(menuScene);
        });

        VBox inputBox = createInputBox();  // Ensure inputBox is created only once

        schedulingRoot.getChildren().addAll(inputBox, backButton, scheduleButton);

     // ...

     Button outputButton = new Button("Output");
     outputButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
     outputButton.setOnAction(event -> {
         // ... (unchanged)
     });

     Button backButton = new Button("Back");
     backButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
     backButton.setOnAction(event -> {
         // Switch back to the menu scene
         primaryStage.setScene(menuScene);
     });

     schedulingRoot.getChildren().addAll(outputButton, backButton);

     barChart = createBarChart();
     schedulingRoot.getChildren().add(barChart);

     ganttChart = new GanttChart();
     schedulingRoot.getChildren().add(ganttChart);

     schedulingScene = new Scene(schedulingRoot, 800, 600);
    }

    private String getSelectedAlgorithm() {
        @SuppressWarnings("unchecked")
        ComboBox<String> comboBox = (ComboBox<String>) ((VBox) menuScene.getRoot()).getChildren().get(0);
        return comboBox.getValue();
    }

    private VBox createButtonBox() {
        Button setBurstTimeButton = new Button("Set Burst Time");
        setBurstTimeButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        setBurstTimeButton.setOnAction(event -> {
            setBurstTime();
        });

        Button setArrivalTimeButton = new Button("Set Arrival Time");
        setArrivalTimeButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        setArrivalTimeButton.setOnAction(event -> {
            setArrivalTime();
        });

        Button setNumProcessesButton = new Button("Set Number of Processes");
        setNumProcessesButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        setNumProcessesButton.setOnAction(event -> {
            setNumProcesses();
        });

        VBox buttonBox = new VBox(30, setBurstTimeButton, setArrivalTimeButton, setNumProcessesButton);
        return buttonBox;
    }
    private void setBurstTime() {
            // Open a dialog for the user to enter burst times
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Set Burst Time");
            dialog.setHeaderText(null);
            dialog.setContentText("Enter burst time for each process (comma-separated):");

            // Show the dialog and wait for the user's input
            dialog.showAndWait().ifPresent(input -> {
                // Process the user's input (you need to add validation logic)
                System.out.println("Burst times entered: " + input);
            });
        }

        private void setArrivalTime() {
            // Open a dialog for the user to enter arrival times
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Set Arrival Time");
            dialog.setHeaderText(null);
            dialog.setContentText("Enter arrival time for each process (comma-separated):");

            // Show the dialog and wait for the user's input
            dialog.showAndWait().ifPresent(input -> {
                // Process the user's input (you need to
                // Process the user's input (you need to add validation logic)
                System.out.println("Arrival times entered: " + input);
            });
        }

        private void setNumProcesses() {
            // Open a dialog for the user to enter the number of processes
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Set Number of Processes");
            dialog.setHeaderText(null);
            dialog.setContentText("Enter the number of processes:");

            // Show the dialog and wait for the user's input
            dialog.showAndWait().ifPresent(input -> {
                // Process the user's input (you need to add validation logic)
                System.out.println("Number of processes entered: " + input);
            });
        }

        private BarChart<String, Number> createBarChart() {
            CategoryAxis xAxis = new CategoryAxis();
            NumberAxis yAxis = new NumberAxis();
            BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
            chart.setAnimated(false);
            chart.setMinWidth(600);

            return chart;
        }

        private void updateBarChart(int[] processes) {
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            for (int i = 0; i < processes.length; i++) {
                series.getData().add(new XYChart.Data<>(String.valueOf(i + 1), processes[i]));
            }

            barChart.getData().clear();
            barChart.getData().add(series);
        }

        private void runSchedulingAlgorithmWithSteps(int[] processes, String algorithm) {
            switch (algorithm) {
                case "First-Come, First-Served (FCFS)":
                    runFCFSWithSteps(processes);
                    break;
                case "Shortest Job First (SJF)":
                    runSJFWithSteps(processes);
                    break;
                case "Round Robin":
                    runRoundRobinWithSteps(processes);
                    break;
                case "Priority":
                    runPriorityWithSteps(processes);
                    break;
                default:
                    // Handle the case where no algorithm is selected
                    break;
            }

            // Update the GanttChart with the final state of the processes
            addGanttChart(processes);
        }

        private void runFCFSWithSteps(int[] processes) {
            // Clear previous content
            stepsTextArea.clear();
            outputTextArea.clear();

            // Start FCFS Scheduling
            runFCFS(processes);

            updateOutputText(processes);

            // Update the bar chart with the final state of the processes
            updateBarChart(processes);
        }

        private void runFCFS(int[] processes) {
            Queue<Integer> processQueue = new LinkedList<>();
            for (int process : processes) {
                processQueue.offer(process);
            }

            // Process the queue in FCFS order
            while (!processQueue.isEmpty()) {
                int currentProcess = processQueue.poll();
                // Simulate processing time (you can customize this part based on your needs)
                simulateProcessingTime(1);

                // Update stepsTextArea for visualization
                updateStepsTextArea(processes, currentProcess);
            }
        }

        private void runSJFWithSteps(int[] processes) {
            // Clear previous content
            stepsTextArea.clear();
            outputTextArea.clear();

            // Start SJF Scheduling
            runSJF(processes);

            updateOutputText(processes);

            // Update the bar chart with the final state of the processes
            updateBarChart(processes);
        }

        private void runSJF(int[] processes) {
            // Sort processes based on burst time (shortest job first)
            List<Pair<Integer, Integer>> processList = new ArrayList<>();
            for (int i = 0; i < processes.length; i++) {
                processList.add(new Pair<>(i, processes[i]));
            }

            processList.sort(Comparator.comparingInt(Pair::getValue));

            AtomicInteger currentTime = new AtomicInteger(0);

            // Process the sorted list
            processList.forEach(pair -> {
                int processIndex = pair.getKey();
                int burstTime = pair.getValue();

                // Simulate processing time
                simulateProcessingTime(burstTime);

                // Update stepsTextArea for visualization
                updateStepsTextArea(processes, processIndex);

                currentTime.addAndGet(burstTime);
            });
        }

        private void runRoundRobinWithSteps(int[] processes) {
            // Clear previous content
            stepsTextArea.clear();
            outputTextArea.clear();

            // Start Round Robin Scheduling
            runRoundRobin(processes);

            updateOutputText(processes);

            // Update the bar chart with the final state of the processes
            updateBarChart(processes);
        }

        private void runRoundRobin(int[] processes) {
            int quantumTime = 2; // Example quantum time (you can customize this)

            Queue<Integer> processQueue = new LinkedList<>();
            for (int process : processes) {
                processQueue.offer(process);
            }

            // Process the queue in Round Robin order
            while (!processQueue.isEmpty()) {
                int currentProcess = processQueue.poll();
                // Simulate processing time (up to the quantum time)
                simulateProcessingTime(Math.min(quantumTime, processes[currentProcess]));

                // Update stepsTextArea for visualization
                updateStepsTextArea(processes, currentProcess);

                // Check if the process is not completed
                if (processes[currentProcess] > quantumTime) {
                    // Reduce the remaining burst time and enqueue the process again
                    processes[currentProcess] -= quantumTime;
                    processQueue.offer(currentProcess);
                }
            }
        }

        private void runPriorityWithSteps(int[] processes) {
            // Clear previous content
            stepsTextArea.clear();
            outputTextArea.clear();

            // Start Priority Scheduling
            runPriority(processes);

            updateOutputText(processes);

            // Update the bar chart with the final state of the processes
            updateBarChart(processes);
        }

        private void runPriority(int[] processes) {
            // Assign priority values (you can customize this based on your needs)
            int[] priorities = {2, 1, 3, 4, 2};

            // Create a list of processes with their priorities
            List<Pair<Integer, Integer>> processList = new ArrayList<>();
            for (int i = 0; i < processes.length; i++) {
                processList.add(new Pair<>(i, priorities[i]));
            }

            // Sort processes based on priority (higher priority first)
            processList.sort(Comparator.comparingInt(Pair::getValue));

            // Process the sorted list
            processList.forEach(pair -> {
                int processIndex = pair.getKey();
                int burstTime = processes[processIndex];

                // Simulate processing time
                simulateProcessingTime(burstTime);

                // Update stepsTextArea for visualization
                updateStepsTextArea(processes, processIndex);
            });
        }

        // Overloaded runFCFS() method without arguments
        private void runFCFS() {
            // If no processes are provided, create a default set of processes
            int[] defaultProcesses = {5, 3, 8, 1, 4};
            runFCFS(defaultProcesses);
        }

        private void simulateProcessingTime(int time) {
            try {
                Thread.sleep(time * 1000); // Sleep for 'time' seconds to simulate processing
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private void updateStepsTextArea(int[] processes, int currentProcess) {
            // Display current state of the processes in stepsTextArea
            StringBuilder stepText = new StringBuilder("Step: " + Arrays.toString(processes) +
                    " (Processing: " + currentProcess + ")\n");

            // Set the color for the specific range
            int startIndex = stepText.indexOf("Step:");
            int endIndex = startIndex + 5;

            // Create a Text node with the desired color
            Text coloredText = new Text(stepText.toString());
            coloredText.setFill(Color.web("#020537"));
            // Append the new text to the TextArea
            stepsTextArea.appendText("\n");
            stepsTextArea.positionCaret(stepsTextArea.getLength());
            stepsTextArea.lookup(".content").setStyle("-fx-background-color: black;");

            //stepsTextArea.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
            stepsTextArea.applyCss();

            // Add the coloredText to the TextArea
            stepsTextArea.appendText("Step: ");
            stepsTextArea.getChildrenUnmodifiable().add(coloredText);
            stepsTextArea.appendText("\n");
        }

        private void updateOutputText(int[] processes) {
            // Display the final state of the processes in outputTextArea
            outputTextArea.clear();
            outputTextArea.appendText("Final Order of Processes: " + Arrays.toString(processes) + "\n");

            // Calculate and display average waiting time and turnaround time
            double avgWaitingTime = calculateAverageWaitingTime(processes);
            double avgTurnaroundTime = calculateAverageTurnaroundTime(processes);

            outputTextArea.appendText("Average Waiting Time: " + avgWaitingTime + "\n");
            outputTextArea.appendText("Average Turnaround Time: " + avgTurnaroundTime + "\n");
        }

        private void addGanttChart(int[] processes) {
            ganttChart.clearChart();
            ganttChart.drawGanttChart(processes);
        }

        private class GanttChart extends VBox {

            private final LinkedList<Rectangle> rectangles = new LinkedList<>();

            public GanttChart() {
                setSpacing(20);
                setStyle("-fx-background-color: black;");
            }

            public void clearChart() {
                rectangles.clear();
                getChildren().clear();
            }

            public void drawGanttChart(int[] processes) {
                double totalWidth = schedulingScene.getWidth() - 20;
                double unitWidth = totalWidth / Arrays.stream(processes).sum();

                int currentX = 0;

                for (int i = 0; i < processes.length; i++) {
                    int processTime = processes[i];

                    Rectangle rectangle = new Rectangle(unitWidth * processTime, 30, Color.BLUE);
                    rectangle.setStroke(Color.WHITE);
                    rectangle.setStrokeWidth(2);
                    rectangle.setFill(Color.BLUE);
                    rectangles.add(rectangle);

                    currentX += unitWidth * processTime;
                }

                getChildren().addAll(rectangles);
            }
        }

        private double calculateAverageWaitingTime(int[] burstTimes) {
            // Assuming processes are executed in FCFS order
            int numProcesses = burstTimes.length;

            // Calculate waiting time for each process
            int[] waitingTimes = new int[numProcesses];
            waitingTimes[0] = 0; // First process has zero waiting time

            for (int i = 1; i < numProcesses; i++) {
                waitingTimes[i] = waitingTimes[i - 1] + burstTimes[i - 1];
            }

            // Calculate average waiting time
            double totalWaitingTime = Arrays.stream(waitingTimes).sum();
            return totalWaitingTime / numProcesses;
        }

        private double calculateAverageTurnaroundTime(int[] burstTimes) {
            // Assuming processes are executed in FCFS order
            int numProcesses = burstTimes.length;

            // Calculate turnaround time for each process
            int[] turnaroundTimes = new int[numProcesses];
            turnaroundTimes[0] = burstTimes[0]; // Turnaround time is burst time for the first process

            for (int i = 1; i < numProcesses; i++) {
                turnaroundTimes[i] = turnaroundTimes[i - 1] + burstTimes[i];
            }

            // Calculate average turnaround time
            double totalTurnaroundTime = Arrays.stream(turnaroundTimes).sum();
            return totalTurnaroundTime / numProcesses;
        }

        private VBox createInputBox() {
            VBox inputBox = new VBox(10);
            inputBox.setAlignment(Pos.CENTER_LEFT);
            inputBox.setStyle("-fx-padding: 10;");

            TextField burstTimeField = new TextField();
            burstTimeField.setPromptText("Enter burst time for each process");

            TextField arrivalTimeField = new TextField();
            arrivalTimeField.setPromptText("Enter arrival time for each process");

            TextField numProcessesField = new TextField();
            numProcessesField.setPromptText("Enter the number of processes");

            inputBox.getChildren().addAll(
                    new Label("Input Parameters:"),
                    burstTimeField,
                    arrivalTimeField,
                    numProcessesField
            );

            return inputBox;
        }

        private String getInputText() {
        	VBox inputBox = (VBox) ((VBox) schedulingScene.getRoot()).getChildren().get(0);
            // Assuming that the input components are the first three children of the inputBox
            TextField burstTimeField = (TextField) inputBox.getChildren().get(1);
            TextField arrivalTimeField = (TextField) inputBox.getChildren().get(2);
            TextField numProcessesField = (TextField) inputBox.getChildren().get(3);

            String burstTimeInput = burstTimeField.getText().trim();
            String arrivalTimeInput = arrivalTimeField.getText().trim();
            String numProcessesInput = numProcessesField.getText().trim();

            // You may want to perform additional validation here

            // Concatenate the inputs into a single string
            return burstTimeInput + " " + arrivalTimeInput + " " + numProcessesInput;
        }

        private int[] processInput(String inputText) {
            if (inputText.trim().isEmpty()) {
                // Handle empty input, for example, show an error message or return a default array
                return new int[0];
            }

            String[] elements = inputText.split("\\s+");
            int[] array = new int[elements.length];

            try {
                for (int i = 0; i < elements.length; i++) {
                    array[i] = Integer.parseInt(elements[i]);
                }
            } catch (NumberFormatException e) {
                // Handle the case where parsing fails (e.g., non-integer input)
                // For now, returning an empty array, but you may choose a different approach
                return new int[0];
            }

            return array;
        }
}