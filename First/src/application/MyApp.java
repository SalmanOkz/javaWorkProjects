package application;

pimport javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class MyApp extends Application{

	public static void main(String[] args) {
		launch(args);

	}
	
	Stage stage;
	Scene scene;

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		stage = primaryStage;
		
		/*
		 * Label lblusername = new Label("Username"); TextField txtuser = new
		 * TextField();
		 * 
		 * Label lblpassword = new Label("Password"); PasswordField txtpass = new
		 * PasswordField();
		 * 
		 * Button btnlogin = new Button("Login");
		 * 
		 * scene = new Scene(btnlogin); stage.setScene(scene);
		 */
		stage.show();
		
	}

}
