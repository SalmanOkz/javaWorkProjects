import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;

public class MineApp extends Application {

	public static void main(String[] args) {
		launch(args);

	}

	@Override
	public void start(Stage stage) throws Exception {
		
		Group root = new Group();
		Scene scene = new Scene(root,Color.BLUE);
		
		stage.setTitle("Mai bhi  khan hu");
		Image icon = new Image("Screenshot 2023-04-13 230538.png");
		stage.getIcons().add(icon);
		stage.setWidth(333);
		stage.setHeight(333);
		//stage.setX(333);
		//stage.setY(333);
		stage.setFullScreen(true);
		stage.setFullScreenExitHint("Such my Dick by pressing D");
		stage.setFullScreenExitKeyCombination(KeyCombination.valueOf("D"));
		
		
		stage.setScene(scene);
		
		stage.show();
		
	}

}
