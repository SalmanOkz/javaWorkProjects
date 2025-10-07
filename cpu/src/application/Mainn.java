package application;


import java.util.Stack;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Mainn extends Application {

    private Stage stage;
    private Stack<Integer> stack; // Use java.util.Stack instead of a custom Stack class

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.stage = new Stage();
        stage.setTitle("DSA Project");

        Button stackButton = new Button("Stack");
        stackButton.setOnAction(e -> stack());

        VBox root = new VBox(10);
        root.getChildren().addAll(stackButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 300, 300);
        stage.setScene(scene);
        stage.show();
    }

    public void stack() {
        this.stack = new Stack<>();
        this.stage = new Stage();
        stage.setTitle("Welcome To Stack");

        Label label = new Label("Enter value to push:");
        TextField textField = new TextField();
        Button pushButton = new Button("Push");
        Button popButton = new Button("Pop");
        Label stackLabel = new Label("Stack: ");

        pushButton.setOnAction(e -> {
            try {
                int value = Integer.parseInt(textField.getText());
                stack.push(value);
                updateStackLabel(stackLabel);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        });

        popButton.setOnAction(e -> {
            try {
                stack.pop();
                updateStackLabel(stackLabel);
            } catch (java.util.EmptyStackException ex) {
                System.out.println("STACK EMPTY");
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(10, 10, 10, 10));
        root.getChildren().addAll(label, textField, pushButton, popButton, stackLabel);

        Scene scene = new Scene(root, 300, 200);
        stage.setScene(scene);
        stage.show();
    }

    private void updateStackLabel(Label stackLabel) {
        StringBuilder stackText = new StringBuilder("Stack: ");
        for (int i = stack.size() - 1; i >= 0; i--) {
            stackText.append(stack.elementAt(i)).append(" ");
        }
        stackLabel.setText(stackText.toString());
    }
}