package view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.text.Font;

public class OverviewSelectionPane extends GridPane {
	
	private TextArea txtProfile, txtSelectedModules, txtReservedModules;
	private Button saveOverviewBtn;
	
	public OverviewSelectionPane() {
		// GridPane styling
		this.setPadding(new Insets(40));
		this.setHgap(30);
		this.setVgap(30);
		this.setStyle("-fx-background-color: #E6F0FA;");
		
		// Initializing TextAreas with placeholder text
		txtProfile = new TextArea("Profile will appear here");
		txtSelectedModules = new TextArea("Selected modules will appear here");
		txtReservedModules = new TextArea("Reserved modules will appear here");
		
		// Styling fonts for all TextAreas and setting preferred heights for them
		txtProfile.setFont(Font.font("Segoe UI", 14));
		txtSelectedModules.setFont(Font.font("Segoe UI", 14));
		txtReservedModules.setFont(Font.font("Segoe UI", 14));
		
		txtProfile.setPrefHeight(150);
		txtSelectedModules.setPrefHeight(200);
		txtReservedModules.setPrefHeight(200);
		
		// Enabling resizing of the TextAres
		GridPane.setHgrow(txtProfile, Priority.ALWAYS);
		GridPane.setHgrow(txtSelectedModules, Priority.ALWAYS);
		GridPane.setHgrow(txtReservedModules, Priority.ALWAYS);
		
		GridPane.setVgrow(txtProfile, Priority.ALWAYS);
		GridPane.setVgrow(txtSelectedModules, Priority.ALWAYS);
		GridPane.setVgrow(txtReservedModules, Priority.ALWAYS);
		
		// Disabling editing of all TextAreas (as they are strictly read only)
		txtProfile.setEditable(false);
		txtSelectedModules.setEditable(false);
		txtReservedModules.setEditable(false);
		
		// Initializing the Save Overview button, styling font and setting preferred height
		saveOverviewBtn = new Button("Save Overview");
		saveOverviewBtn.setFont(Font.font("Segoe UI", 14));
		saveOverviewBtn.setPrefHeight(35);
		
		// Arranging the button in a centered HBox
		HBox button = new HBox(saveOverviewBtn);
		button.setAlignment(Pos.CENTER);
		
		// Adding all TextAreas and button to the GridPane
		add(txtProfile, 0, 0, 2, 1);
		add(txtSelectedModules, 0, 1);
		add(txtReservedModules, 1, 1);
		add(button, 0, 2, 2, 1);
		
		
	}
	
	// Getter methods to access TextAreas from the controller
	public TextArea getTxtProfile() {
		return txtProfile;
	}
	
	public TextArea getTxtSelectedModules() {
		return txtSelectedModules;
	}
	
	public TextArea getTxtReservedModules() {
		return txtReservedModules;
	}
	
	// Method to add an event handler to the Save Overview button
	public void addSaveOverviewBtnHandler(EventHandler<ActionEvent> handler) {
		saveOverviewBtn.setOnAction(handler);	
	}

}
