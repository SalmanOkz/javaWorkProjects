package javafx.application;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

public class Demo2 extends Application {

	public static void main(String[] args) {
		launch();

	}
	Stage stage;
	Scene scene;
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		
		stage = primaryStage;
		// Fields for user name and password
		Label lbluserName = new Label("UserName");
		TextField UserName = new TextField();
		
		Label lblPassword = new Label();
		PasswordField lblpass = new PasswordField();
		
		Button btnlogin = new Button("Login");
		Button btnRegister = new Button("Register");
		
		  //scene = new Scene(); 
		  stage.setScene(scene);
		  stage.show();
		  
		  
	}

}
