package view;

import java.time.LocalDate;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import model.Course;
import model.Name;

public class CreateStudentProfilePane extends GridPane {

	private ComboBox<Course> cboCourses;
	private DatePicker inputDate;
	private TextField txtFirstName, txtSurname,  txtPnumber, txtEmail;
	private Button btnCreateProfile;

	public CreateStudentProfilePane() {
		//styling
		this.setVgap(15);
		this.setHgap(20);
		this.setAlignment(Pos.CENTER);
		this.setStyle("-fx-background-color: #E6F0FA;");

		ColumnConstraints column0 = new ColumnConstraints();
		column0.setHalignment(HPos.RIGHT);

		this.getColumnConstraints().addAll(column0);
		
		//create labels
		Label lblTitle = new Label("Select course: ");
		Label lblPnumber = new Label("Input P number: ");
		Label lblFirstName = new Label("Input first name: ");
		Label lblSurname = new Label("Input surname: ");
		Label lblEmail = new Label("Input email: ");
		Label lblDate = new Label("Input date: ");
		
		
		//styling the font and size of all labels
		lblTitle.setFont(Font.font("Segoe UI", 14));
		lblPnumber.setFont(Font.font("Segoe UI", 14));
		lblFirstName.setFont(Font.font("Segoe UI", 14));
		lblSurname.setFont(Font.font("Segoe UI", 14));
		lblEmail.setFont(Font.font("Segoe UI", 14));
		lblDate.setFont(Font.font("Segoe UI", 14));
		
		//initialise combobox
		cboCourses = new ComboBox<Course>(); //this is populated via method towards end of class
		
		//setup text fields
		txtFirstName = new TextField();
		txtSurname = new TextField();
		txtPnumber = new TextField();
		txtEmail = new TextField();
		
		inputDate = new DatePicker();
		
		//styling the font and size of all the input fields
		cboCourses.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");
		
		txtFirstName.setFont(Font.font("Segoe UI", 13));
		txtSurname.setFont(Font.font("Segoe UI", 13));
		txtPnumber.setFont(Font.font("Segoe UI", 13));
		txtEmail.setFont(Font.font("Segoe UI", 13));
		
		inputDate.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 13;");
		
		//initialise create profile button
		btnCreateProfile = new Button("Create Profile");
		
		//styling the font and size of the button 
		btnCreateProfile.setFont(Font.font("Segoe UI", 14));

		//add controls and labels to container
		this.add(lblTitle, 0, 0);
		this.add(cboCourses, 1, 0);

		this.add(lblPnumber, 0, 1);
		this.add(txtPnumber, 1, 1);
		
		this.add(lblFirstName, 0, 2);
		this.add(txtFirstName, 1, 2);

		this.add(lblSurname, 0, 3);
		this.add(txtSurname, 1, 3);
		
		this.add(lblEmail, 0, 4);
		this.add(txtEmail, 1, 4);
		
		this.add(lblDate, 0, 5);
		this.add(inputDate, 1, 5);
			
		this.add(new HBox(), 0, 6);
		this.add(btnCreateProfile, 1, 6);
	}
	
	//method to allow the controller to add courses to the combobox
	public void addCourseDataToComboBox(Course[] courses) {
		cboCourses.getItems().addAll(courses);
		cboCourses.getSelectionModel().select(0); //select first course by default
	}
	
	//methods to retrieve the form selection/input
	public Course getSelectedCourse() {
		return cboCourses.getSelectionModel().getSelectedItem();
	}
	
	public String getStudentPnumber() {
		return txtPnumber.getText();
	}
	
	public Name getStudentName() {
		return new Name(txtFirstName.getText(), txtSurname.getText());
	}

	public String getStudentEmail() {
		return txtEmail.getText();
	}
	
	public LocalDate getStudentDate() {
		return inputDate.getValue();
	}
	
	
	//method to attach the create student profile button event handler
	public void addCreateStudentProfileHandler(EventHandler<ActionEvent> handler) {
		btnCreateProfile.setOnAction(handler);
	}
	
	//additional setter methods used by the LoadHandler to restore saved student profile data 
	public void setSelectedCourse(Course course) {
		cboCourses.getSelectionModel().select(course);;
	}
	
	public void setStudentPnumber(String Pnumber) {
		txtPnumber.setText(Pnumber);
	}
	
	public void setStudentName(Name name) {
		txtFirstName.setText(name.getFirstName());
		txtSurname.setText(name.getFamilyName());
	}
	
	public void setStudentEmail(String email) {
		txtEmail.setText(email);
	}
	
	public void setStudentDate(LocalDate date) {
		inputDate.setValue(date);
	}

}
