package application;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Student extends Application {

    private final ObservableList<Process> processes = FXCollections.observableArrayList();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Scheduling Algorithm Simulator");

        TableView<Process> tableView = createTableView();
        LineChart<Number, Number> lineChart = createLineChart();

        GridPane gridPane = createGridPane(tableView, lineChart);

        Scene scene = new Scene(gridPane, 800, 600);
        primaryStage.setScene(scene);

        primaryStage.show();
    }

    private TableView<Process> createTableView() {
        TableView<Process> tableView = new TableView<>();
        tableView.setEditable(true);

        TableColumn<Process, String> processNameCol = new TableColumn<>("Process Name");
        processNameCol.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        processNameCol.setMinWidth(100);

        TableColumn<Process, Integer> burstTimeCol = new TableColumn<>("Burst Time");
        burstTimeCol.setCellValueFactory(cellData -> cellData.getValue().burstTimeProperty().asObject());
        burstTimeCol.setMinWidth(100);

        TableColumn<Process, Integer> priorityCol = new TableColumn<>("Priority");
        priorityCol.setCellValueFactory(cellData -> cellData.getValue().priorityProperty().asObject());
        priorityCol.setMinWidth(100);

        tableView.getColumns().addAll(processNameCol, burstTimeCol, priorityCol);
        tableView.setItems(processes);

        return tableView;
    }

    private LineChart<Number, Number> createLineChart() {
        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Process Execution Timeline");

        return lineChart;
    }

    private GridPane createGridPane(TableView<Process> tableView, LineChart<Number, Number> lineChart) {
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));

        Button fcfsButton = new Button("FCFS");
        fcfsButton.setOnAction(e -> runAlgorithm("FCFS", lineChart));

        Button priorityButton = new Button("Priority");
        priorityButton.setOnAction(e -> runAlgorithm("Priority", lineChart));

        Button sjfButton = new Button("SJF");
        sjfButton.setOnAction(e -> runAlgorithm("SJF", lineChart));

        Button roundRobinButton = new Button("Round Robin");
        roundRobinButton.setOnAction(e -> runAlgorithm("Round Robin", lineChart));

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(fcfsButton, priorityButton, sjfButton, roundRobinButton);

        gridPane.add(tableView, 0, 0, 2, 1);
        gridPane.add(buttonBox, 0, 1, 2, 1);
        gridPane.add(lineChart, 0, 2, 2, 1);

        return gridPane;
    }

    private void runAlgorithm(String algorithm, LineChart<Number, Number> lineChart) {
        switch (algorithm) {
            case "FCFS":
                runFCFS(lineChart);
                break;
            case "Priority":
                runPriority(lineChart);
                break;
            case "SJF":
                runSJF(lineChart);
                break;
            case "Round Robin":
                runRoundRobin(lineChart);
                break;
            default:
                System.out.println("Invalid algorithm");
        }
    }

    private void runFCFS(LineChart<Number, Number> lineChart) {
        // Implement FCFS algorithm
        // ...

        // Example: Updating the line chart with dummy data
        updateLineChart(lineChart);
    }

    private void runPriority(LineChart<Number, Number> lineChart) {
        // Implement Priority algorithm
        // ...

        // Example: Updating the line chart with dummy data
        updateLineChart(lineChart);
    }

    private void runSJF(LineChart<Number, Number> lineChart) {
        // Implement SJF algorithm
        // ...

        // Example: Updating the line chart with dummy data
        updateLineChart(lineChart);
    }

    private void runRoundRobin(LineChart<Number, Number> lineChart) {
        // Implement Round Robin algorithm
        // ...

        // Example: Updating the line chart with dummy data
        updateLineChart(lineChart);
    }

    private void updateLineChart(LineChart<Number, Number> lineChart) {
        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName("Process Execution");

        // Dummy data
        series.getData().add(new XYChart.Data<>(1, 5));
        series.getData().add(new XYChart.Data<>(2, 8));
        series.getData().add(new XYChart.Data<>(3, 3));

        lineChart.getData().clear();
        lineChart.getData().add(series);
    }
}

class Process {
    private final String name;
    private final Integer burstTime;
    private final Integer priority;

    public Process(String name, Integer burstTime, Integer priority) {
        this.name = name;
        this.burstTime = burstTime;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public Integer getBurst
