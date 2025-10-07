package application;

import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class GanttChart extends HBox {

    private List<Rectangle> rectangles;

    public GanttChart() {
        rectangles = new ArrayList<>();
    }

    public void clear() {
        rectangles.clear();
        getChildren().clear();
    }

    public void drawChart(int[] processes) {
        clear();

        double totalWidth = getWidth();
        double totalProcesses = processes.length;

        for (int i = 0; i < processes.length; i++) {
            double processWidth = totalWidth * processes[i] / totalProcesses;

            Rectangle rectangle = new Rectangle(processWidth, 30);
            rectangle.setFill(generateRandomColor());
            rectangles.add(rectangle);
        }

        getChildren().addAll(rectangles);
    }

    private Color generateRandomColor() {
        return Color.rgb((int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256));
    }
}
