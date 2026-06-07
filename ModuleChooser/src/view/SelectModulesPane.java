package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.text.Font;
import model.Module;

public class SelectModulesPane extends GridPane {
	
	 private ListView<Module> selectedB1ModulesLV, selectedB2ModulesLV, unselectedB3_4ModulesLV, selectedB3_4ModulesLV;
	 private ObservableList<Module> selectedB1Modules, selectedB2Modules, unselectedB3_4Modules, selectedB3_4Modules;
	 private Button addBtn, removeBtn, resetBtn, submitBtn;
	 private TextField txtCredits;
	 
	 public SelectModulesPane() {
		 
		 // GridPane styling
		 this.setPadding(new Insets(20));
		 this.setHgap(20);
		 this.setVgap(20);
		 this.setStyle("-fx-background-color: #E6F0FA;");
		 
		 // Creating labels and applying font and padding
		 Label lblSelectedB1Modules = new Label("Selected Block 1 modules");
		 Label lblSelectedB2Modules = new Label("Selected Block 2 modules");
		 Label lblUnselectedB3_4Modules = new Label("Unselected Block 3/4 modules");
		 Label lblSelectedB3_4Modules = new Label("Selected Block 3/4 modules");
		 Label lblBlock3_4 = new Label("Block 3/4");
		 Label lblCurrentCredits = new Label("Current Credits:");
		 
		 lblSelectedB1Modules.setPadding(new Insets(10, 0, 0, 3));
		 lblSelectedB2Modules.setPadding(new Insets(0, 0, 0, 3));
		 lblUnselectedB3_4Modules.setPadding(new Insets(10, 0, 0, 1));
		 lblSelectedB3_4Modules.setPadding(new Insets(0, 0, 0, 1));
		 
		 lblSelectedB1Modules.setFont(Font.font("Segoe UI", 14));
		 lblSelectedB2Modules.setFont(Font.font("Segoe UI", 14));
		 lblUnselectedB3_4Modules.setFont(Font.font("Segoe UI", 14));
		 lblSelectedB3_4Modules.setFont(Font.font("Segoe UI", 14));
		 lblBlock3_4.setFont(Font.font("Segoe UI", 14));
		 lblCurrentCredits.setFont(Font.font("Segoe UI", 14));
		 
		 // Initializing ObservableLists for all blocks. These will be filled
		 // accordingly in the controller's handler methods 
		 // This setup allows easy updating of the lists, particularly for block 3/4 modules
		 selectedB1Modules = FXCollections.observableArrayList();
		 selectedB2Modules = FXCollections.observableArrayList();
		 unselectedB3_4Modules = FXCollections.observableArrayList();
		 selectedB3_4Modules = FXCollections.observableArrayList();
		 
		 // Initializing ListViews and setting their items to the ObservableLists
		 selectedB1ModulesLV = new ListView<Module>(selectedB1Modules);
		 selectedB2ModulesLV = new ListView<Module>(selectedB2Modules);
		 unselectedB3_4ModulesLV = new ListView<Module>(unselectedB3_4Modules);
		 selectedB3_4ModulesLV = new ListView<Module>(selectedB3_4Modules);
		 
		 // Styling ListViews and applying a preferred size
		 selectedB1ModulesLV.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");
		 selectedB2ModulesLV.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");
		 unselectedB3_4ModulesLV.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");
		 selectedB3_4ModulesLV.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");
		 
		 selectedB1ModulesLV.setPrefSize(400, 250);
		 selectedB2ModulesLV.setPrefSize(400, 250);
		 unselectedB3_4ModulesLV.setPrefSize(400, 250);
		 selectedB3_4ModulesLV.setPrefSize(400, 250);
		 
		 
		 // Initializing buttons and text field and setting font and preferred sizes
		 addBtn = new Button("Add");
		 removeBtn = new Button("Remove");
		 resetBtn = new Button("Reset");
		 submitBtn = new Button("Submit");
		 
		 addBtn.setFont(Font.font("Segoe UI", 14));
		 removeBtn.setFont(Font.font("Segoe UI", 14));
		 resetBtn.setFont(Font.font("Segoe UI", 14));
		 submitBtn.setFont(Font.font("Segoe UI", 14));
		 
		 addBtn.setPrefWidth(80);
		 removeBtn.setPrefWidth(80);
		 resetBtn.setPrefWidth(80);
		 submitBtn.setPrefWidth(80);
		 
		 txtCredits = new TextField();
		 txtCredits.setEditable(false);
		 txtCredits.setFont(Font.font("Segoe UI", 13));		 
		 txtCredits.setPrefWidth(60);
		 
		 // Neatly arranging buttons, labels and the text field in an HBox
		 HBox hbox1 = new HBox(lblBlock3_4, addBtn, removeBtn);
		 HBox hbox2 = new HBox(lblCurrentCredits, txtCredits);
		 HBox hbox3 = new HBox(resetBtn, submitBtn);
		 
		 // Aligning the HBox to the center and correcting spacing between items inside the HBox
		 hbox1.setAlignment(Pos.CENTER);
		 hbox1.setSpacing(30);
		 hbox2.setAlignment(Pos.BOTTOM_CENTER);
		 hbox2.setSpacing(20);
		 hbox3.setAlignment(Pos.BOTTOM_CENTER);
		 hbox3.setSpacing(30);
		 
		 // Enabling resizing of ListViews
		 GridPane.setHgrow(selectedB1ModulesLV, Priority.ALWAYS);
		 GridPane.setHgrow(selectedB2ModulesLV, Priority.ALWAYS);
		 GridPane.setHgrow(unselectedB3_4ModulesLV, Priority.ALWAYS);
		 GridPane.setHgrow(selectedB3_4ModulesLV, Priority.ALWAYS);
		 
		 GridPane.setVgrow(selectedB1ModulesLV, Priority.ALWAYS);
		 GridPane.setVgrow(selectedB2ModulesLV, Priority.ALWAYS);
		 GridPane.setVgrow(unselectedB3_4ModulesLV, Priority.ALWAYS);
		 GridPane.setVgrow(selectedB3_4ModulesLV, Priority.ALWAYS);
		 
		 // Adding all the children to the GridPane
		 add(lblSelectedB1Modules, 0, 0);
		 add(selectedB1ModulesLV, 0, 1);
		 add(lblUnselectedB3_4Modules, 1, 0);
		 add(unselectedB3_4ModulesLV, 1, 1);
		 add(hbox1, 1, 2);
		 add(lblSelectedB2Modules, 0, 3);
		 add(selectedB2ModulesLV, 0, 4);
		 add(lblSelectedB3_4Modules, 1, 3);
		 add(selectedB3_4ModulesLV, 1, 4);
		 add(hbox2, 0, 5, 2, 1);
		 add(hbox3, 0, 6, 2, 1);
		 
		 
	 }
	 
	 // Getter and setter methods for controller access
	 public String getTxtCredits() {
		 return txtCredits.getText();
	 }
	 
	 public void setTxtCredits(String credits) {
		 txtCredits.setText(credits);
	 }
	 
	 public ListView<Module> getSelectedB1ModulesLV() {
		 return selectedB1ModulesLV;
	 }
	 
	 public ListView<Module> getSelectedB2ModulesLV() {
		 return selectedB2ModulesLV;
	 }
	 
	 public ListView<Module> getUnselectedB3_4ModulesLV() {
		 return unselectedB3_4ModulesLV;
	 }
	 
	 public ListView<Module> getSelectedB3_4ModulesLV() {
		 return selectedB3_4ModulesLV;
	 }
	 
	 public ObservableList<Module> getSelectedB1Modules() {
		 return selectedB1Modules;
	 }
	 
	 public ObservableList<Module> getSelectedB2Modules() {
		 return selectedB2Modules;
	 }
	 
	 public ObservableList<Module> getUnselectedB3_4Modules() {
		 return unselectedB3_4Modules;
	 }
	 
	 public ObservableList<Module> getSelectedB3_4Modules() {
		 return selectedB3_4Modules;
	 }
	 
	 // Adding button handlers for the controller
	 public void addAddBtnHandler(EventHandler<ActionEvent> handler) {
		 addBtn.setOnAction(handler);
	 }
	 
	 public void addRemoveBtnHandler(EventHandler<ActionEvent> handler) {
		 removeBtn.setOnAction(handler);
	 }
	 
	 public void addResetBtnHandler(EventHandler<ActionEvent> handler) {
		 resetBtn.setOnAction(handler);
	 }
	 
	 public void addSubmitBtnHandler(EventHandler<ActionEvent> handler) {
		 submitBtn.setOnAction(handler);
	 }

}
