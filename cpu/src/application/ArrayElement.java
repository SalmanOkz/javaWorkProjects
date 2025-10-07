package application;

import javafx.scene.shape.Rectangle;

public class ArrayElement extends Rectangle {
    public ArrayElement(int value) {
        // Set properties of the rectangle based on the value
        setWidth(50);
        setHeight(value * 5); // Adjust the scaling as needed
    }
}
