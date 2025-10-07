package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.Random;

public class SortingVisualizerApp extends Application {

    private static final int LIST_SIZE = 10; // You can adjust the size

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Sorting Visualizer");

        // Part 1: Skeleton GUI
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(8);
        grid.setHgap(10);

        Label algorithmLabel = new Label("Select Algorithm:");
        GridPane.setConstraints(algorithmLabel, 0, 0);

        ComboBox<String> algorithmComboBox = new ComboBox<>();
        algorithmComboBox.getItems().addAll("Insertion Sort", "Selection Sort", "Quick Sort",
                "Merge Sort", "Heap Sort", "Radix Sort");
        algorithmComboBox.setValue("Insertion Sort");
        GridPane.setConstraints(algorithmComboBox, 1, 0);

        Button generateButton = new Button("Generate Lists");
        GridPane.setConstraints(generateButton, 0, 1);

        Button sortButton = new Button("Sort");
        GridPane.setConstraints(sortButton, 1, 1);

        TextArea outputTextArea = new TextArea();
        outputTextArea.setEditable(false);
        outputTextArea.setMinHeight(200);
        GridPane.setConstraints(outputTextArea, 0, 2, 2, 1);

        grid.getChildren().addAll(algorithmLabel, algorithmComboBox, generateButton, sortButton, outputTextArea);

        Scene scene = new Scene(grid, 300, 300);
        primaryStage.setScene(scene);

        // Part 2: Generate Lists
        ListGenerator listGenerator = new ListGenerator();

        // Part 3: Implement Sorting Algorithms
        SortingAlgorithms sortingAlgorithms = new SortingAlgorithms();

        // Part 4: Event Handlers
        generateButton.setOnAction(e -> {
            int[] inOrder = listGenerator.generateInOrderList(LIST_SIZE);
            int[] reverseOrder = listGenerator.generateReverseOrderList(LIST_SIZE);
            int[] almostOrder = listGenerator.generateAlmostOrderList(LIST_SIZE);
            int[] random = listGenerator.generateRandomList(LIST_SIZE);

            outputTextArea.clear();
            outputTextArea.appendText("In Order List: " + Arrays.toString(inOrder) + "\n\n");
            outputTextArea.appendText("Reverse Order List: " + Arrays.toString(reverseOrder) + "\n\n");
            outputTextArea.appendText("Almost Order List: " + Arrays.toString(almostOrder) + "\n\n");
            outputTextArea.appendText("Random List: " + Arrays.toString(random));
        });

        sortButton.setOnAction(e -> {
            String selectedAlgorithm = algorithmComboBox.getValue();
            int[] listToSort = {}; // Set the appropriate list based on your choice

            // Call the corresponding sorting algorithm
            switch (selectedAlgorithm) {
                case "Insertion Sort":
                    sortingAlgorithms.insertionSort(listToSort);
                    break;
                case "Selection Sort":
                    sortingAlgorithms.selectionSort(listToSort);
                    break;
                case "Quick Sort":
                    sortingAlgorithms.quickSort(listToSort, 0, listToSort.length - 1);
                    break;
                case "Merge Sort":
                    sortingAlgorithms.mergeSort(listToSort, 0, listToSort.length - 1);
                    break;
                case "Heap Sort":
                    sortingAlgorithms.heapSort(listToSort);
                    break;
                case "Radix Sort":
                    sortingAlgorithms.radixSort(listToSort);
                    break;
            }

            outputTextArea.clear();
            outputTextArea.appendText(selectedAlgorithm + " Result: " + Arrays.toString(listToSort));
        });

        primaryStage.show();
    }
}

class ListGenerator {
    private Random random = new Random();

    public int[] generateInOrderList(int size) {
        int[] list = new int[size];
        for (int i = 0; i < size; i++) {
            list[i] = i;
        }
        return list;
    }

    public int[] generateReverseOrderList(int size) {
        int[] list = new int[size];
        for (int i = 0; i < size; i++) {
            list[i] = size - i - 1;
        }
        return list;
    }

    public int[] generateAlmostOrderList(int size) {
        int[] list = generateInOrderList(size);
        // Shuffle the array to make it almost ordered
        for (int i = 0; i < size / 10; i++) {
            int index1 = random.nextInt(size);
            int index2 = random.nextInt(size);
            // Swap elements at index1 and index2
            int temp = list[index1];
            list[index1] = list[index2];
            list[index2] = temp;
        }
        return list;
    }

    public int[] generateRandomList(int size) {
        int[] list = new int[size];
        for (int i = 0; i < size; i++) {
            list[i] = random.nextInt(100); // You can adjust the upper bound
        }
        return list;
    }
}

class SortingAlgorithms {
    // Implement sorting algorithms (Insertion, Selection, Quick, Merge, Heap, Radix)
    // ...
	public void insertionSort(int[] array) {
	    int n = array.length;
	    for (int i = 1; i < n; ++i) {
	        int key = array[i];
	        int j = i - 1;

	        while (j >= 0 && array[j] > key) {
	            array[j + 1] = array[j];
	            j = j - 1;
	        }
	        array[j + 1] = key;
	    }
	}
	public void selectionSort(int[] array) {
	    int n = array.length;

	    for (int i = 0; i < n-1; i++) {
	        int minIndex = i;
	        for (int j = i+1; j < n; j++) {
	            if (array[j] < array[minIndex]) {
	                minIndex = j;
	            }
	        }

	        int temp = array[minIndex];
	        array[minIndex] = array[i];
	        array[i] = temp;
	    }
	}
	public void quickSort(int[] array, int low, int high) {
	    if (low < high) {
	        int pi = partition(array, low, high);
	        quickSort(array, low, pi - 1);
	        quickSort(array, pi + 1, high);
	    }
	}

	private int partition(int[] array, int low, int high) {
	    int pivot = array[high];
	    int i = (low - 1);
	    for (int j = low; j < high; j++) {
	        if (array[j] < pivot) {
	            i++;
	            int temp = array[i];
	            array[i] = array[j];
	            array[j] = temp;
	        }
	    }
	    int temp = array[i + 1];
	    array[i + 1] = array[high];
	    array[high] = temp;

	    return i + 1;
	}
	public void mergeSort(int[] array, int low, int high) {
	    if (low < high) {
	        int mid = (low + high) / 2;
	        mergeSort(array, low, mid);
	        mergeSort(array, mid + 1, high);
	        merge(array, low, mid, high);
	    }
	}

	private void merge(int[] array, int low, int mid, int high) {
	    int[] leftArray = Arrays.copyOfRange(array, low, mid + 1);
	    int[] rightArray = Arrays.copyOfRange(array, mid + 1, high + 1);

	    int i = 0, j = 0, k = low;

	    while (i < leftArray.length && j < rightArray.length) {
	        if (leftArray[i] <= rightArray[j]) {
	            array[k++] = leftArray[i++];
	        } else {
	            array[k++] = rightArray[j++];
	        }
	    }

	    while (i < leftArray.length) {
	        array[k++] = leftArray[i++];
	    }

	    while (j < rightArray.length) {
	        array[k++] = rightArray[j++];
	    }
	}
	public void heapSort(int[] array) {
	    int n = array.length;

	    for (int i = n / 2 - 1; i >= 0; i--) {
	        heapify(array, n, i);
	    }

	    for (int i = n - 1; i > 0; i--) {
	        int temp = array[0];
	        array[0] = array[i];
	        array[i] = temp;

	        heapify(array, i, 0);
	    }
	}

	private void heapify(int[] array, int n, int i) {
	    int largest = i;
	    int left = 2 * i + 1;
	    int right = 2 * i + 2;

	    if (left < n && array[left] > array[largest]) {
	        largest = left;
	    }

	    if (right < n && array[right] > array[largest]) {
	        largest = right;
	    }

	    if (largest != i) {
	        int swap = array[i];
	        array[i] = array[largest];
	        array[largest] = swap;

	        heapify(array, n, largest);
	    }
	}
	public void radixSort(int[] array) {
	    int max = getMax(array);

	    for (int exp = 1; max / exp > 0; exp *= 10) {
	        countingSort(array, exp);
	    }
	}

	private int getMax(int[] array) {
	    int max = array[0];
	    for (int i = 1; i < array.length; i++) {
	        if (array[i] > max) {
	            max = array[i];
	        }
	    }
	    return max;
	}

	private void countingSort(int[] array, int exp) {
	    int n = array.length;
	    int[] output = new int[n];
	    int[] count = new int[10];
	    Arrays.fill(count, 0);

	    for (int i = 0; i < n; i++) {
	        count[(array[i] / exp) % 10]++;
	    }

	    for (int i = 1; i < 10; i++) {
	        count[i] += count[i - 1];
	    }

	    for (int i = n - 1; i >= 0; i--) {
	        output[count[(array[i] / exp) % 10] - 1] = array[i];
	        count[(array[i] / exp) % 10]--;
	    }

	    System.arraycopy(output, 0, array, 0, n);
	}

}
