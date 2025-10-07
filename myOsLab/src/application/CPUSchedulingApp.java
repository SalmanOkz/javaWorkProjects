package application;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class CPUSchedulingApp extends Application {

    private final String[] algorithms = {"FCFS", "SJF", "Round Robin", "Priority"};
    private ComboBox<String> algorithmComboBox;
    private TextField[] arrivalTimeFields = new TextField[4];
    private TextField[] burstTimeFields = new TextField[4];
    private TextField quantumTimeField;
    private TextField[] priorityFields = new TextField[4];
    private TableView<Process> processTable;
    private TextArea resultArea;
    private BarChart<String, Number> ganttChart;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Top section: Algorithm selection and process details input
        VBox topBox = new VBox(10);
        topBox.setAlignment(Pos.CENTER);

        algorithmComboBox = new ComboBox<>(FXCollections.observableArrayList(algorithms));
        algorithmComboBox.setValue(algorithms[0]);

        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(5);
        inputGrid.addRow(0, new Label("Process"), new Label("Arrival Time"), new Label("Burst Time"), new Label("Quantum Time (RR)"), new Label("Priority (P)"));

        for (int i = 0; i < 4; i++) {
            arrivalTimeFields[i] = new TextField();
            burstTimeFields[i] = new TextField();
            priorityFields[i] = new TextField();
            inputGrid.addRow(i + 1, new Label("P" + (i + 1)), arrivalTimeFields[i], burstTimeFields[i], (i == 0 ? quantumTimeField = new TextField() : new Label("")), priorityFields[i]);
        }

        Button simulateButton = new Button("Simulate");
        simulateButton.setOnAction(event -> simulateAlgorithm());

        topBox.getChildren().addAll(new Label("Select Algorithm:"), algorithmComboBox, inputGrid, simulateButton);
        root.setTop(topBox);

     // Center section: Process table
        processTable = new TableView<>();
        processTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        processTable.setMinWidth(700); // Set a minimum width for the TableView

        TableColumn<Process, Integer> processNumberCol = new TableColumn<>("Process No.");
        processNumberCol.setCellValueFactory(cellData -> cellData.getValue().processNumberProperty().asObject());
        processNumberCol.setPrefWidth(100);

        TableColumn<Process, Integer> arrivalTimeCol = new TableColumn<>("Arrival Time");
        arrivalTimeCol.setCellValueFactory(cellData -> cellData.getValue().arrivalTimeProperty().asObject());
        arrivalTimeCol.setPrefWidth(100);

        TableColumn<Process, Integer> burstTimeCol = new TableColumn<>("Burst Time");
        burstTimeCol.setCellValueFactory(cellData -> cellData.getValue().burstTimeProperty().asObject());
        burstTimeCol.setPrefWidth(100);

        TableColumn<Process, Integer> completionTimeCol = new TableColumn<>("Completion Time");
        completionTimeCol.setCellValueFactory(cellData -> cellData.getValue().completionTimeProperty().asObject());
        completionTimeCol.setPrefWidth(120);

        TableColumn<Process, Double> waitingTimeCol = new TableColumn<>("Waiting Time");
        waitingTimeCol.setCellValueFactory(cellData -> cellData.getValue().waitingTimeProperty().asObject());
        waitingTimeCol.setPrefWidth(120);

        TableColumn<Process, Double> turnaroundTimeCol = new TableColumn<>("Turnaround Time");
        turnaroundTimeCol.setCellValueFactory(cellData -> cellData.getValue().turnaroundTimeProperty().asObject());
        turnaroundTimeCol.setPrefWidth(120);

        processTable.getColumns().addAll(processNumberCol, arrivalTimeCol, burstTimeCol, completionTimeCol, waitingTimeCol, turnaroundTimeCol);
        root.setCenter(processTable);

        // Bottom section: Result area and Gantt chart
        VBox bottomBox = new VBox(10);
        bottomBox.setAlignment(Pos.CENTER);

        resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefHeight(100);
        bottomBox.getChildren().addAll(new Label("Results:"), resultArea);

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        ganttChart = new BarChart<>(xAxis, yAxis);
        ganttChart.setTitle("Gantt Chart");

        bottomBox.getChildren().add(ganttChart);
        root.setBottom(bottomBox);

        // Scene setup
        Scene scene = new Scene(root, 1100, 900);
        primaryStage.setTitle("CPU Scheduling Simulator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void simulateAlgorithm() {
        List<Process> processes = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            int arrivalTime = Integer.parseInt(arrivalTimeFields[i].getText());
            int burstTime = Integer.parseInt(burstTimeFields[i].getText());
            int priority = priorityFields[i].getText().isEmpty() ? 0 : Integer.parseInt(priorityFields[i].getText());
            processes.add(new Process(i + 1, arrivalTime, burstTime, priority));
        }

        String selectedAlgorithm = algorithmComboBox.getValue();
        switch (selectedAlgorithm) {
            case "FCFS":
                simulateFCFS(processes);
                break;
            case "SJF":
                simulateSJF(processes);
                break;
            case "Round Robin":
                int quantumTime = Integer.parseInt(quantumTimeField.getText());
                simulateRoundRobin(processes, quantumTime);
                break;
            case "Priority":
                simulatePriority(processes);
                break;
        }

        updateTable(processes);
        displayResults(processes);
        drawGanttChart(processes);
    }

    private void simulateFCFS(List<Process> processes) {
        processes.sort((p1, p2) -> Integer.compare(p1.getArrivalTime(), p2.getArrivalTime()));
        int currentTime = 0;
        for (Process process : processes) {
            if (currentTime < process.getArrivalTime()) {
                currentTime = process.getArrivalTime();
            }
            process.setCompletionTime(currentTime + process.getBurstTime());
            process.setTurnaroundTime(process.getCompletionTime() - process.getArrivalTime());
            process.setWaitingTime(process.getTurnaroundTime() - process.getBurstTime());
            currentTime = process.getCompletionTime();
        }
    }

    private void simulateSJF(List<Process> processes) {
        processes.sort((p1, p2) -> Integer.compare(p1.getBurstTime(), p2.getBurstTime()));
        int currentTime = 0;
        for (Process process : processes) {
            if (currentTime < process.getArrivalTime()) {
                currentTime = process.getArrivalTime();
            }
            process.setCompletionTime(currentTime + process.getBurstTime());
            process.setTurnaroundTime(process.getCompletionTime() - process.getArrivalTime());
            process.setWaitingTime(process.getTurnaroundTime() - process.getBurstTime());
            currentTime = process.getCompletionTime();
        }
    }

    private void simulateRoundRobin(List<Process> processes, int quantumTime) {
        Queue<Process> queue = new LinkedList<>(processes);
        int currentTime = 0;

        while (!queue.isEmpty()) {
            Process currentProcess = queue.poll();
            
            // Ensure we start at the process arrival time or current time, whichever is later
            currentTime = Math.max(currentTime, currentProcess.getArrivalTime());

            if (currentProcess.getBurstTime() > quantumTime) {
                // Process still has remaining burst time after this quantum
                currentProcess.setBurstTime(currentProcess.getBurstTime() - quantumTime);
                currentTime += quantumTime;
                queue.add(currentProcess); // Re-add process to queue
            } else {
                // Process finishes within this quantum
                currentTime += currentProcess.getBurstTime();
                currentProcess.setCompletionTime(currentTime);
                currentProcess.setTurnaroundTime(currentProcess.getCompletionTime() - currentProcess.getArrivalTime());
                currentProcess.setWaitingTime(currentProcess.getTurnaroundTime() - currentProcess.getBurstTime());
            }
        }
    }



    private void simulatePriority(List<Process> processes) {
        // Sort processes based on priority (lower value indicates higher priority)
        processes.sort((p1, p2) -> Integer.compare(p1.getPriority(), p2.getPriority()));
        
        int currentTime = 0;
        for (Process process : processes) {
            // If the current time is less than the arrival time of the process, advance the current time
            if (currentTime < process.getArrivalTime()) {
                currentTime = process.getArrivalTime();
            }
            // Calculate completion time
            process.setCompletionTime(currentTime + process.getBurstTime());
            // Calculate turnaround time
            process.setTurnaroundTime(process.getCompletionTime() - process.getArrivalTime());
            // Calculate waiting time
            process.setWaitingTime(process.getTurnaroundTime() - process.getBurstTime());
            // Advance the current time to the completion time of the current process
            currentTime = process.getCompletionTime();
        }
    }

    private void updateTable(List<Process> processes) {
        // Sort processes by process number
        processes.sort(Comparator.comparingInt(Process::getProcessNumber));

        // Update TableView
        ObservableList<Process> processList = FXCollections.observableArrayList(processes);
        processTable.setItems(processList);
    }

    private void displayResults(List<Process> processes) {
        double totalWaitingTime = 0;
        double totalTurnaroundTime = 0;
        for (Process process : processes) {
            totalWaitingTime += process.getWaitingTime();
            totalTurnaroundTime += process.getTurnaroundTime();
        }
        double averageWaitingTime = totalWaitingTime / processes.size();
        double averageTurnaroundTime = totalTurnaroundTime / processes.size();

        resultArea.setText("Average Waiting Time: " + averageWaitingTime + "\n" +
                "Average Turnaround Time: " + averageTurnaroundTime);
    }

    private void drawGanttChart(List<Process> processes) {
        ganttChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();

        for (Process process : processes) {
            series.getData().add(new XYChart.Data<>("P" + process.getProcessNumber(), process.getCompletionTime()));
        }

        ganttChart.getData().add(series);
    }
}
