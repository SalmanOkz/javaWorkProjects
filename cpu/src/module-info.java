module cpu {
	requires javafx.controls;
	requires java.management;
	
	opens application to javafx.graphics, javafx.fxml;
}
