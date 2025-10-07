package application;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import java.util.Arrays;
import java.util.Random;

public class JAAVA extends Application {

    private Stage primaryStage;
    private Scene menuScene;
    private Scene sortingScene;

    private BarChart<String, Number> barChart;
    private TextArea outputTextArea;
    private TextArea stepsTextArea;
    private Random rand = new Random();
    private ComboBox<String> sortingAlgorithmsComboBox;
    private HBox inputBox; // Define inputBox

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        createMenuScene();
        createSortingScene();

        primaryStage.setTitle("Merge Sort Visualizer");
        primaryStage.setScene(menuScene);
        primaryStage.show();
    }

    private void createMenuScene() {
        VBox menuRoot = new VBox();
        menuRoot.setStyle("-fx-background-color: rgb(2, 05, 55); -fx-font-size: 16px; -fx-text-fill: white;");
        menuRoot.setAlignment(Pos.CENTER);

        sortingAlgorithmsComboBox = new ComboBox<>();
        sortingAlgorithmsComboBox.getItems().addAll("Merge Sort", "Quick Sort", "Bubble Sort", "Insertion Sort");
        sortingAlgorithmsComboBox.setValue("Bubble Sort"); // Set default algorithm
        sortingAlgorithmsComboBox.setStyle("-fx-font-size: 20px; -fx-background-color: #000000; -fx-text-fill: white;");
        sortingAlgorithmsComboBox.setPrefWidth(400); // Set your preferred width
        sortingAlgorithmsComboBox.setLayoutX(400); // Set the X position in the layout

        HBox algorithmBox = new HBox();
        Label sortingAlgorithmLabel = new Label("SORTING ALGORITHM:  ");
        sortingAlgorithmLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold; text-transform: uppercase;");
        algorithmBox.getChildren().addAll(sortingAlgorithmLabel, sortingAlgorithmsComboBox);
        algorithmBox.setAlignment(Pos.TOP_LEFT);
        algorithmBox.setStyle("-fx-padding: 10;");

        Button startSortingButton = new Button("Start Sorting");
        startSortingButton.setStyle("-fx-font-size: 24px; -fx-background-color: #000000; -fx-text-fill: white;");
        startSortingButton.setPrefWidth(200); // Set your preferred width
        startSortingButton.setPrefHeight(60); // Set your preferred height

        startSortingButton.setOnAction(event -> {
            // Switch to the sorting scene
            primaryStage.setScene(sortingScene);
        });

        menuRoot.getChildren().addAll(algorithmBox, startSortingButton);
        menuScene = new Scene(menuRoot, 800, 600);
    }

    private void createSortingScene() {
        VBox sortingRoot = new VBox();
        sortingRoot.setStyle("-fx-background-color: rgb(2, 05, 55); -fx-font-size: 16px; -fx-text-fill: white;");

        inputBox = createInputBox(); // Initialize the inputBox

        Button sortButton = new Button("Press to Sort the Array");
        sortButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        sortButton.setOnAction(event -> {
            String inputText = getInputText();
            System.out.println("Input Text: " + inputText);

            int[] array = processInput(inputText);
            System.out.println("Array: " + Arrays.toString(array));

            String selectedAlgorithm = sortingAlgorithmsComboBox.getValue();
            System.out.println("Selected Algorithm: " + selectedAlgorithm);

            runSortingAlgorithmWithSteps(array, selectedAlgorithm);
        });


        Button generateButton = new Button("Generate Random Array");
        generateButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        generateButton.setOnAction(event -> {
            int[] array = generateRandomArray(10, 50, 300);
            setInputText(Arrays.toString(array).replaceAll("[\\[\\],]", ""));
        });

        HBox buttonBox = new HBox(30, sortButton, generateButton);
        buttonBox.setAlignment(Pos.BASELINE_LEFT);
        buttonBox.setStyle("-fx-padding: 10;");

        // Back button
        Button backButton = new Button("Back");
        backButton.setStyle("-fx-font-size: 18px; -fx-background-color: navy; -fx-text-fill: white;");
        backButton.setOnAction(event -> {
            // Switch back to the menu scene
            primaryStage.setScene(menuScene);
        });

        stepsTextArea = new TextArea();
        stepsTextArea.setStyle("-fx-font-size: 14px; -fx-text-fill: white; -fx-background-color: black;");
        stepsTextArea.setMinHeight(100); // Increased the height
        sortingRoot.getChildren().addAll(inputBox, buttonBox, backButton, stepsTextArea);
        
        outputTextArea = new TextArea();
        outputTextArea.setStyle("-fx-font-size: 14px; -fx-text-fill: white; -fx-control-inner-background: #020537;");
        outputTextArea.setMinHeight(20); // Increased the height
        sortingRoot.getChildren().add(outputTextArea);



        barChart = createBarChart();
        sortingRoot.getChildren().add(barChart);

        sortingScene = new Scene(sortingRoot, 800, 600);
    }


    private HBox createInputBox() {
        TextField inputField = new TextField();
        inputField.setPromptText("Enter integers separated by space");
        inputField.setStyle("-fx-font-size: 24px; -fx-text-fill: white; -fx-background-color: #000000;");
        inputField.setMinHeight(40); // Adjusted the height

        HBox inputBox = new HBox(10, inputField);
        inputBox.setStyle("-fx-padding: 20;"); // Added padding
        return inputBox;
    }

    private BarChart<String, Number> createBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setAnimated(false);
        chart.setMinWidth(600);

        return chart;
    }

    private String getInputText() {
        if (inputBox != null && inputBox.getChildren().size() > 0) {
            TextField inputField = (TextField) inputBox.getChildren().get(0);
            return inputField.getText();
        }
        return "";
    }

    private void setInputText(String text) {
        if (inputBox != null && inputBox.getChildren().size() > 0) {
            TextField inputField = (TextField) inputBox.getChildren().get(0);
            inputField.setText(text);
        }
    }

    private void updateBarChart(int[] array) {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (int i = 0; i < array.length; i++) {
            series.getData().add(new XYChart.Data<>(String.valueOf(i + 1), array[i]));
        }

        barChart.getData().clear();
        barChart.getData().add(series);
    }

    private void updateOutputText(int[] array) {
        StringBuilder builder = new StringBuilder();
        for (int value : array) {
            builder.append(value).append(" ");
        }
        outputTextArea.setText(builder.toString().trim());

        // Set the text color to black and background color to white
        outputTextArea.setStyle("-fx-font-size: 14px; -fx-text-fill: white; -fx-control-inner-background: #020537;");

    }

    private void runSortingAlgorithmWithSteps(int[] array, String algorithm) {
        switch (algorithm) {
            case "Merge Sort":
                runMergeSortWithSteps(array);
                break;
            case "Quick Sort":
                runQuickSortWithSteps(array);
                break;
            case "Bubble Sort":
                runBubbleSortWithSteps(array);
                break;
            case "Insertion Sort":
                runInsertionSortWithSteps(array);
                break;
            default:
                // Handle the case where no algorithm is selected
                break;
        }
    }

    private void runMergeSortWithSteps(int[] array) {
        // Clear previous content
        stepsTextArea.clear();
        outputTextArea.clear();

        // Start Merge Sort
        mergeSort(array, 0, array.length - 1);

        updateOutputText(array);

        // Update the bar chart with the final state of the array
        updateBarChart(array);
    }

 // Add these methods to your MergeSortVisualizer class

    private void runQuickSortWithSteps(int[] array) {
        // Clear previous content
        stepsTextArea.clear();
        outputTextArea.clear();

        // Start Quick Sort
        quickSort(array, 0, array.length - 1);

        updateOutputText(array);

        // Update the bar chart with the final state of the array
        updateBarChart(array);
    }

    private void quickSort(int[] array, int low, int high) {
        if (low < high) {
            // Find pivot element such that elements smaller than pivot are on the left,
            // and elements greater than pivot are on the right
            int pivotIndex = partition(array, low, high);

            // Recursively sort the sub-arrays
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;

                // Swap array[i] and array[j]
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;

                // Update stepsTextArea for visualization
                updateStepsTextArea(array, low, high, i, j);
            }
        }

        // Swap array[i+1] and array[high] (pivot)
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        // Update stepsTextArea for visualization
        updateStepsTextArea(array, low, high, i + 1, high);

        return i + 1;
    }

    private void runBubbleSortWithSteps(int[] array) {
        // Clear previous content
        stepsTextArea.clear();
        outputTextArea.clear();

        // Start Bubble Sort
        bubbleSort(array);

        updateOutputText(array);

        // Update the bar chart with the final state of the array
        updateBarChart(array);
    }

    private void bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap array[j] and array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                    // Update stepsTextArea for visualization
                    updateStepsTextArea(array, j, j + 1);
                }
            }
        }
    }

    private void runInsertionSortWithSteps(int[] array) {
        // Clear previous content
        stepsTextArea.clear();
        outputTextArea.clear();

        // Start Insertion Sort
        insertionSort(array);

        updateOutputText(array);

        // Update the bar chart with the final state of the array
        updateBarChart(array);
    }

    private void insertionSort(int[] array) {
        int n = array.length;
        for (int i = 1; i < n; ++i) {
            int key = array[i];
            int j = i - 1;

            // Move elements of array[0..i-1] that are greater than key to one position ahead of their current position
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;

                // Update stepsTextArea for visualization
                updateStepsTextArea(array, i, j + 1);
            }

            array[j + 1] = key;
        }
    }


    private void mergeSort(int[] array, int left, int right) {
        if (left < right) {
            // Find the middle point
            int mid = left + (right - left) / 2;

            // Recursively sort first and second halves
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);

            // Merge the sorted halves
            merge(array, left, mid, right);
        }
    }

    private void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temporary arrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data to temporary arrays L[] and R[]
        for (int i = 0; i < n1; ++i) {
            L[i] = array[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            R[j] = array[mid + 1 + j];
        }

        // Merge the temporary arrays
        int i = 0, j = 0;

        // Initial index of merged subarray array
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;

            // Update stepsTextArea for visualization
            updateStepsTextArea(array, left, mid, right, k, i, j);
        }

        // Copy remaining elements of L[] if there are any
        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;

            // Update stepsTextArea for visualization
            updateStepsTextArea(array, left, mid, right, k, i, j);
        }

        // Copy remaining elements of R[] if there are any
        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;

            // Update stepsTextArea for visualization
            updateStepsTextArea(array, left, mid, right, k, i, j);
        }
    }


    private void updateStepsTextArea(int[] array, int... indices) {
        // Display current state of the array in stepsTextArea
        StringBuilder stepText = new StringBuilder("Step: " + Arrays.toString(array) + " (");

        for (int index : indices) {
            stepText.append(index).append(", ");
        }

        // Remove the trailing comma and space
        if (indices.length > 0) {
            stepText.setLength(stepText.length() - 2);
        }

        stepText.append(")\n");

        // Set the color for the specific range
        int startIndex = stepText.indexOf("Step:");
        int endIndex = startIndex + 5;

        // Create a Text node with the desired color
        Text coloredText = new Text(stepText.toString());
        coloredText.setFill(Color.web("#020537"));

        // Append the new text to the TextArea
        stepsTextArea.appendText("\n");
        stepsTextArea.positionCaret(stepsTextArea.getLength());  // Move the caret to the end
        stepsTextArea.setStyle("-fx-fill: #020537;");  // Apply style to the specified range
        stepsTextArea.insertText(stepsTextArea.getLength(), stepText.toString());
    }

    private int[] generateRandomArray(int size, int minValue, int maxValue) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = rand.nextInt(maxValue - minValue + 1) + minValue;
        }
        return array;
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
    }}
