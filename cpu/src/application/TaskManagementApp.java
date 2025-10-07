package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class TaskManagementApp extends Application {

    private List<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Task Management System");

        Hyperlink addTaskLink = createStyledHyperlink("Add Task");
        Hyperlink viewTasksLink = createStyledHyperlink("View Tasks");

        VBox addTaskBox = createStyledVBox(addTaskLink);
        VBox viewTasksBox = createStyledVBox(viewTasksLink);

        addTaskLink.setOnAction(e -> openAddTaskForm());
        viewTasksLink.setOnAction(e -> openViewTasks());

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(20);

        grid.add(addTaskBox, 0, 0);
        grid.add(viewTasksBox, 1, 0);

        Scene scene = new Scene(grid, 600, 200);
        primaryStage.setScene(scene);

        primaryStage.show();
    }

    private VBox createStyledVBox(Hyperlink hyperlink) {
        VBox vbox = new VBox(hyperlink);
        vbox.setAlignment(Pos.CENTER);
        vbox.setStyle("-fx-background-color: #000000; -fx-padding: 10; -fx-border-radius: 10;");
        return vbox;
    }

    private Hyperlink createStyledHyperlink(String text) {
        Hyperlink hyperlink = new Hyperlink(text);
        hyperlink.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        return hyperlink;
    }

    private void openAddTaskForm() {
        Stage addTaskStage = new Stage();
        addTaskStage.setTitle("Add Task");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(10);
        grid.setHgap(10);

  
        TextField taskNameField = new TextField();
        TextArea taskDescriptionArea = new TextArea();

        grid.add(new Label("Task Name:"), 0, 0);
        grid.add(taskNameField, 1, 0);

        grid.add(new Label("Task Description:"), 0, 1);
        grid.add(taskDescriptionArea, 1, 1);

        Button addButton = new Button("Add Task");
        addButton.setOnAction(e ->
        {
            
            if (validateInput(taskNameField, taskDescriptionArea)) {
                Task task = new Task(taskNameField.getText(), taskDescriptionArea.getText());
                tasks.add(task);
                addTaskStage.close();
            } else
            {
            	
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Please fill in all the fields correctly.");
                alert.showAndWait();
            }
        });

        grid.add(addButton, 1, 2);

        Scene scene = new Scene(grid, 400, 200);
        addTaskStage.setScene(scene);

        addTaskStage.show();
    }

    private void openViewTasks() {
        Stage viewTasksStage = new Stage();
        viewTasksStage.setTitle("View Tasks");

        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(10);

        for (Task task : tasks) {
            HBox taskBox = new HBox();
            taskBox.setAlignment(Pos.CENTER);
            taskBox.setSpacing(10);

            Label taskLabel = new Label(task.toString());

            
            Button completeButton = new Button("Complete");
            completeButton.setOnAction(e -> {
                task.setCompleted(true);
                updateViewTasks(vbox);
            });

            taskBox.getChildren().addAll(taskLabel, completeButton);
            vbox.getChildren().add(taskBox);
        }

        Scene scene = new Scene(vbox, 400, 300);
        viewTasksStage.setScene(scene);

        viewTasksStage.show();
    }

    private void updateViewTasks(VBox vbox) {
        vbox.getChildren().clear();

        for (Task task : tasks) {
            HBox taskBox = new HBox();
            taskBox.setAlignment(Pos.CENTER);
            taskBox.setSpacing(10);

            Label taskLabel = new Label(task.toString());

            Button completeButton = new Button("Complete");
            completeButton.setOnAction(e -> {
                task.setCompleted(true);
                updateViewTasks(vbox);
            });

            taskBox.getChildren().addAll(taskLabel, completeButton);
            vbox.getChildren().add(taskBox);
        }
    }

    private boolean validateInput(TextField taskNameField, TextArea taskDescriptionArea) {
        return !taskNameField.getText().isEmpty() && !taskDescriptionArea.getText().isEmpty();
    }

    private static class Task {
        private String name;
        private String description;
        private boolean completed;

        public Task(String name, String description) {
            this.name = name;
            this.description = description;
            this.completed = false;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        @Override
        public String toString() {
            return "Task: " + name + "\nDescription: " + description + "\nStatus: " +
                    (completed ? "Completed" : "Pending");
        }
    }
}
