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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.text.Font;
import model.Module;

public class ReserveModulesPane extends GridPane {
	
	private ListView<Module> unselectedReservedB3_4ModulesLV, reservedB3_4ModulesLV;
	private ObservableList<Module> unselectedReservedB3_4Modules, reservedB3_4Modules;
	private Button reserveAddBtn, reserveRemoveBtn, confirmBtn;
	
	public ReserveModulesPane() {
		// GridPane styling
		this.setPadding(new Insets(20, 20, 20 ,20));
		this.setHgap(20);
		this.setVgap(20);
		this.setStyle("-fx-background-color: #E6F0FA;");

		// Creating labels for the list views and instructions as well as adjusting padding and font
		Label lblUnselectedB3_4Modules = new Label("Unselected Block 3/4 modules");
		Label lblReservedBlock3_4Modules = new Label("Reserved Block 3/4 modules");
		Label lblReserveOneModule = new Label("Reserve one optional module");
		
		lblUnselectedB3_4Modules.setPadding(new Insets(35, 0, 0, 13));
		lblReservedBlock3_4Modules.setPadding(new Insets(35, 0, 0, 13));
		
		lblUnselectedB3_4Modules.setFont(Font.font("Segoe UI", 14));
		lblReservedBlock3_4Modules.setFont(Font.font("Segoe UI", 14));
		lblReserveOneModule.setFont(Font.font("Segoe UI", 14));

		// Initializing empty ObservableLists for both list views which will be filled in the controller's handler methods
		unselectedReservedB3_4Modules = FXCollections.observableArrayList();
		reservedB3_4Modules = FXCollections.observableArrayList();
		
		// Initializing ListViews and linking them to their respective ObservableLists
		unselectedReservedB3_4ModulesLV = new ListView<Module>(unselectedReservedB3_4Modules);
		reservedB3_4ModulesLV = new ListView<Module>(reservedB3_4Modules);
		
		// Styling font and size of the list view contents
		unselectedReservedB3_4ModulesLV.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");
		reservedB3_4ModulesLV.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");

		unselectedReservedB3_4ModulesLV.setPrefSize(200, 250);
		reservedB3_4ModulesLV.setPrefSize(200, 250);

		// Creating buttons, styling font and size and setting a preferred width
		reserveAddBtn = new Button("Add");
		reserveRemoveBtn = new Button("Remove");
		confirmBtn = new Button("Confirm");
		
		reserveAddBtn.setFont(Font.font("Segoe UI", 14));
		reserveRemoveBtn.setFont(Font.font("Segoe UI", 14));
		confirmBtn.setFont(Font.font("Segoe UI", 14));
		
		reserveAddBtn.setPrefWidth(80);
		reserveRemoveBtn.setPrefWidth(80);
		confirmBtn.setPrefWidth(80);

		// Neatly arranging buttons and instruction label in an HBox and setting position, spacing and padding
		HBox hbox1 = new HBox(lblReserveOneModule, reserveAddBtn, reserveRemoveBtn, confirmBtn);
		hbox1.setAlignment(Pos.BOTTOM_CENTER);
		hbox1.setSpacing(30);
		hbox1.setPadding(new Insets(10, 0, 30, 0));

		// Enabling resizing of list views
		GridPane.setVgrow(unselectedReservedB3_4ModulesLV, Priority.ALWAYS);
		GridPane.setVgrow(reservedB3_4ModulesLV, Priority.ALWAYS);
		
		GridPane.setHgrow(unselectedReservedB3_4ModulesLV, Priority.ALWAYS);
		GridPane.setHgrow(reservedB3_4ModulesLV, Priority.ALWAYS);

		// Adding margin around the list views for neat spacing
		GridPane.setMargin(unselectedReservedB3_4ModulesLV, new Insets(10));
		GridPane.setMargin(reservedB3_4ModulesLV, new Insets(10));

		// Adding all labels, list views and buttons to the grid
		add(lblUnselectedB3_4Modules, 0, 0);
		add(lblReservedBlock3_4Modules, 1, 0);
		add(unselectedReservedB3_4ModulesLV, 0, 1);
		add(reservedB3_4ModulesLV, 1, 1);
		add(hbox1, 0, 2, 2, 1);

	}


	// Getter methods to access list views and observable lists in the controller
	public ListView<Module> getUnselectedReservedB3_4ModulesLV() {
		return unselectedReservedB3_4ModulesLV;
	}

	public ListView<Module> getReservedB3_4ModulesLV() {
		return reservedB3_4ModulesLV;
	}

	public ObservableList<Module> getUnselectedReservedB3_4Modules() {
		return unselectedReservedB3_4Modules;
	}

	public ObservableList<Module> getReservedB3_4Modules() {
		return reservedB3_4Modules;
	}

	// Methods to add event handlers to buttons
	public void addReserveAddBtnHandler(EventHandler<ActionEvent> handler) {
		reserveAddBtn.setOnAction(handler);
	}

	public void addReserveRemoveBtnHandler(EventHandler<ActionEvent> handler) {
		reserveRemoveBtn.setOnAction(handler);
	}

	public void addConfirmBtnHandler(EventHandler<ActionEvent> handler) {
		confirmBtn.setOnAction(handler);
	}

}
