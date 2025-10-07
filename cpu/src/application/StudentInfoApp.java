package application;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentInfoApp extends Application {

    private final List<Student> students = new ArrayList<>();
    private ListView<Student> listView;
    private TextField nameField;
    private TextField idField;
    private ComboBox<Integer> semesterComboBox;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Student Information");
         
        //Components for User Interface
        nameField = new TextField();
        idField = new TextField();
        semesterComboBox = new ComboBox<>();
        semesterComboBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8);

        Button addButton = new Button("Add Student");
        Button sortButton = new Button("Sort by ID");

        listView = new ListView<>();
        
        //Setting Event Handlers
        addButton.setOnAction(e -> addStudent());
        sortButton.setOnAction(e -> sortStudentsById());
        
        //Setting up Vbox & adding UI components
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        vbox.setBackground(new Background(new BackgroundFill(Color.LIGHTBLUE, null, null))); // Set the background color

        vbox.getChildren().addAll(
                createLabelWithField("Name: ", nameField),
                createLabelWithField("ID: ", idField),
                createLabelWithField("Semester: ", semesterComboBox),
                addButton,
                sortButton,
                listView
        );

        Scene scene = new Scene(vbox, 300, 400); //setting scene & stage
        primaryStage.setScene(scene);

        primaryStage.show();
    }
    private HBox createLabelWithField(String labelText, Control field) {
        Label label = new Label(labelText);
        label.setStyle("-fx-font-weight: bold;");
        HBox hbox = new HBox(5, label, field);
        return hbox;
    }


    private void addStudent() {
        String name = nameField.getText();
        String id = idField.getText();
        Integer semester = semesterComboBox.getValue();

        if (name.isEmpty() || id.isEmpty() || semester == null) {
            showAlert("Error", "Please enter all fields");
            return;
        }

        if (id.length() != 5 || !id.matches("\\d+")) {
            showAlert("Error", "ID must be a 5-digit number");
            return;
        }

        students.add(new Student(name, id, semester));
        updateListView();

        // Clear the input fields
        nameField.clear();
        idField.clear();
    }

    private void sortStudentsById() {
        Collections.sort(students);
        updateListView();
    }

    private void updateListView() {
        listView.getItems().setAll(students);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static class Student implements Comparable<Student> {
        private String name;
        private String id;
        private int semester;

        public Student(String name, String id, int semester) {
            this.name = name;
            this.id = id;
            this.semester = semester;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", ID: " + id + ", Semester: " + semester;
        }

        @Override
        public int compareTo(Student other) {
            return this.id.compareTo(other.id);
        }
    }
}
