import javax.management.Notification;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Banana extends Notification{

	public static void main(String[] args) {
		launch(args);

	}
	Stage stage;
	Scene scene;
	

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		stage = primaryStage;
		
		
		  Label lblusername = new Label("Username"); 
		  TextField txtuser = new TextField();
		  
		  Label lblpassword = new Label("Password"); 
		  PasswordField txtpass = new PasswordField();
		  
		  Button btnlogin = new Button("Login");
		  //signup btn
		  Button btnregister = new Button("Register");
		  
		  // layout
		  HBox h1 = new HBox(20, lblusername, txtuser);
		  HBox h2 = new HBox (20, lblpassword, txtpass);
		  HBox h3 = new HBox(20, btnlogin, btnregister);
		  
		  VBox v = new VBox(20, h1, h2, h3);
		  
		  scene = new Scene(v); 
		  stage.setScene(scene);
		 
		stage.show();
	}

}
