package pakistan;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class CPUSchedulingAlgorithm extends Application{

	public static void main(String[] args) {
		launch(args);

	}
@override
public void start(Stage primaryStage) {
    primaryStage.setTitle("CPU Scheduling");

    TableView<Process> tableView = new TableView<>();
    tableView.setEditable(true);

    TableColumn<Process, String> processColumn = new TableColumn<>("Process");
    processColumn.setCellValueFactory(new PropertyValueFactory<>("processName"));

    TableColumn<Process, Integer> burstTimeColumn = new TableColumn<>("Burst Time");
    burstTimeColumn.setCellValueFactory(new PropertyValueFactory<>("burstTime"));

    TableColumn<Process, Integer> priorityColumn = new TableColumn<>("Priority");
    priorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));

    tableView.getColumns().addAll(processColumn, burstTimeColumn, priorityColumn);

    ObservableList<Process> processes = FXCollections.observableArrayList(
            new Process("P1", 10, 3),
            new Process("P2", 5, 1),
            new Process("P3", 8, 2)
    );
    

}
