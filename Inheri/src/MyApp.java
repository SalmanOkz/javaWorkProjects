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

public class MyApp extends Application{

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
		
		btnlogin.setOnAction(new EventHandler<ActionEvent>() {
			
			@Override
			public void handle(ActionEvent event) {
				String uname = txtuser.getText();
				String pass = txtpass.getText();
				
				if(uname.equalsIgnoreCase("Ali") && pass.equals("123")) {
					Alert alert = new Alert(AlertType.INFORMATION);
					alert.setHeaderText(null);
					alert.setContentText("Login successfull");
					alert.show();
				}
				else {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setHeaderText(null);
					alert.setContentText("Login Failed");
					alert.show();
				}
				
			}
		});
		
		btnregister.setOnAction(new EventHandler<ActionEvent>() {
			
			@Override
			public void handle(ActionEvent event) {
			getRegisterationForm();
				
			}
		});
		
		
	}
	
	
	void getRegisterationForm() {
		
		Label lblname = new Label("Name");
		TextField txtname = new TextField();
		
		Label lblemail = new Label("Email");
		TextField txtemail = new TextField();

		Label lblgender = new Label("Gender");
		RadioButton rbmale = new RadioButton("MAle");
		RadioButton rbfemale = new RadioButton("FeMAle");

		Label lblcity = new Label("City");
		ComboBox<String> cmbcity = new ComboBox<>();
		cmbcity.getItems().add("Khi");
		cmbcity.getItems().add("lahore");
		cmbcity.getItems().add("Isl");

		Label lblphone = new Label("Phone");
		TextField txtphone = new TextField();
		
		Button btnreg = new Button("Register");
		
		GridPane gp = new GridPane();
		
		gp.add(lblname, 1, 1);
		gp.add(txtname, 2, 1);

		gp.add(lblemail, 1, 2);
		gp.add(txtemail, 2, 2);
		
		Scene scene_register  = new Scene(gp);
		stage.setScene(scene_register);
		stage.show();
		
		
	}

}