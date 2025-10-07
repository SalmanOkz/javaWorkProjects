

import structure.Node;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class CPCC extends Application {
	Node head = null;
	Node tail = null;
	int index = 0;
	int counter = 0;

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage llt) throws Exception {
		Label text = new Label("Linked list");
		text.setFont(Font.font("Times New Roman", FontWeight.BOLD, 52));
		Button back = new Button("Back");
		Font fnt = Font.font("Times New Roman", FontWeight.BOLD, 18);
		back.setFont(fnt);
		back.setAlignment(Pos.CENTER);
		back.setPrefWidth(100);
		back.setPrefHeight(30);
		TextField tf1 = new TextField();
		TextField tf2 = new TextField();
		TextField tf3 = new TextField();
		Button add = new Button("Add First");
		add.setPrefSize(140, 35);
		add.setFont(Font.font("Times New Roman", FontWeight.BOLD, 15));

		Button addlast = new Button("Add Last");
		addlast.setPrefSize(140, 35);
		addlast.setFont(Font.font("Times New Roman", FontWeight.BOLD, 15));

		Button delfirst = new Button("Remove First");
		delfirst.setPrefSize(140, 35);
		delfirst.setFont(Font.font("Times New Roman", FontWeight.BOLD, 15));

		Button dellast = new Button("Remove Last");
		dellast.setPrefSize(140, 35);
		dellast.setFont(Font.font("Times New Roman", FontWeight.BOLD, 15));

		Button search = new Button("Search");
		search.setPrefSize(140, 35);
		search.setFont(Font.font("Times New Roman", FontWeight.BOLD, 15));

		Button clear = new Button("Clear");
		clear.setPrefSize(140, 35);
		clear.setFont(Font.font("Times New Roman", FontWeight.BOLD, 15));
		ListView<String> display = new ListView<String>();

		GridPane gp = new GridPane();
		final int cols = 13;
		for (int i = 0; i < cols; i++) {
			ColumnConstraints colConst = new ColumnConstraints();
			colConst.setPercentWidth(100.0 / cols);
			gp.getColumnConstraints().add(colConst);
		}
		final int rows = 8;
		for (int i = 0; i < rows; i++) {
			RowConstraints rowConst = new RowConstraints();
			rowConst.setPercentHeight(100.0 / rows);
			gp.getRowConstraints().add(rowConst);
		}
		gp.add(back, 0, 0, 2, 1);
		gp.add(text, 5, 0, 4, 1);
		gp.add(add, 1, 2, 2, 1);
		gp.add(tf1, 3, 2, 3, 1);
		gp.add(addlast, 1, 3, 2, 1);
		gp.add(tf2, 3, 3, 3, 1);
		gp.add(delfirst, 1, 4, 2, 1);
		gp.add(dellast, 1, 5, 3, 1);
		gp.add(search, 1, 6, 2, 1);
		gp.add(tf3, 3, 6, 3, 1);
		gp.add(clear, 1, 7, 2, 1);
		gp.add(display, 8, 2, 4, 4);

		Scene scene = new Scene(gp, 900, 500);
		llt.setScene(scene);
		llt.show();
		back.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent arg0) {
				Home screen = new Home();
				try {
					screen.start(llt);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		tf1.addEventHandler(KeyEvent.KEY_TYPED, new EventHandler<KeyEvent>() {
			public void handle(KeyEvent t) {
				if (t.getCharacter().length() > 0) {
					char ar[] = t.getCharacter().toCharArray();
					char ch = ar[t.getCharacter().toCharArray().length - 1];
					if (!(ch >= '0' && ch <= '9')) {
						t.consume();
					}
				}
			}
		});
		add.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent event) {
				if (tf1.getText().length() > 0) {
					int val = Integer.parseInt(tf1.getText());
					Node newnode = new Node();
					newnode.value = val;
					newnode.next = null;

					if (head == null) {
						newnode.previous = null;
						head = newnode;
					} else {
						Node tempnode = head;
						while (tempnode.next != null) {
							tempnode = tempnode.next;
						}
						tempnode.next = newnode;
						tail = newnode;
						newnode.previous = tempnode;

					}
					String text = tf1.getText().toString();
					display.getItems().add(text);
					counter++;
					tf1.clear();
				} else if (tf1.getText().length() <= 0) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("Please! Enter a Valid Number");
					alert.show();
					tf1.clear();
				}
			}
		});
		addlast.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent event) {
				if (tf2.getText().length() > 0) {
					Node newnode = new Node();
					int val = Integer.parseInt(tf2.getText());
					newnode.value = val;
					newnode.previous = tail;
					tail.next = newnode;
					tail = newnode;
					System.out.println("tail has value = " + tail.value);
					newnode.next = null;

					display.getItems().add(counter, tf2.getText());
					counter++;
					tf2.clear();
				} else {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("Please! Enter a Valid Number");
					alert.show();
					tf2.clear();
				}
			}
		});
		delfirst.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent arg0) {
				if (head == null) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("LinkedList is Empty: ");
					alert.show();
					tf1.clear();
				} else {
					head = head.next;

					display.getItems().remove(index);
					counter--;
					tf1.clear();
				}
			}
		});
		dellast.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent arg0) {
				if (head == null) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("LinkedList is Empty: ");
					alert.show();
					tf1.clear();
				} else {
					tail = tail.previous;
					tail.next = null;
					int current = counter - 1;
					display.getItems().remove(current);
					counter--;
					tf1.clear();
				}
			}
		});
		search.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent event) {
				boolean check = false;
				int ind = 0;
				String find = tf3.getText();
				for (int i = 0; i < 5; i++) {
					if (display.getItems().contains(tf3.getText())) {
						check = true;
						ind = display.getItems().indexOf(tf3.getText());
					}
				}
				if (check == true) {
					Alert alert = new Alert(AlertType.CONFIRMATION);
					alert.setContentText("LinkedList contains " + find + " at index " + (ind + 1));
					alert.show();
					tf3.clear();
				} else {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("Entered value does not exist in Linkedlist");
					alert.show();
					tf3.clear();
				}
			}
		});
		clear.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent event) {
				display.getItems().clear();
				counter = 1;
			}
		});
	}

}
