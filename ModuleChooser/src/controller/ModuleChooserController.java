package controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import model.Block;
import model.Course;
import model.Module;
import model.Name;
import model.StudentProfile;
import view.CreateStudentProfilePane;
import view.ModuleChooserMenuBar;
import view.ModuleChooserRootPane;
import view.OverviewSelectionPane;
import view.ReserveModulesPane;
import view.SelectModulesPane;

public class ModuleChooserController {

	//fields to be used throughout class
	private StudentProfile model;
	private ModuleChooserRootPane view;
	
	private CreateStudentProfilePane cspp;
	private SelectModulesPane smp;
	private ReserveModulesPane rmp;
	private OverviewSelectionPane osp;
	
	private ModuleChooserMenuBar mstmb;
	

	public ModuleChooserController(StudentProfile model, ModuleChooserRootPane view) {
		//initialise model and view fields
		this.model = model;
		this.view = view;
		
		//initialise view subcontainer fields
		cspp = view.getCreateStudentProfilePane();
		mstmb = view.getModuleSelectionToolMenuBar();
		smp = view.getSelectModulesPane();
		rmp = view.getReserveModulesPane();
		osp = view.getOverviewSelectionPane();
		

		//add courses to combobox in create student profile pane using the generateAndGetCourses helper method below
		cspp.addCourseDataToComboBox(generateAndGetCourses());

		//attach event handlers to view using private helper method
		this.attachEventHandlers();
	}

	
	//helper method - used to attach event handlers
	private void attachEventHandlers() {
		//attach an event handler to the create student profile pane
		cspp.addCreateStudentProfileHandler(new CreateStudentProfileHandler());
		
		//attach an event handler to the menu bar that closes the application
		mstmb.addExitHandler(e -> System.exit(0));
		
		//attach event handlers for the buttons in the "Selected Modules" pane
		smp.addAddBtnHandler(new AddBtnHandler());
		smp.addRemoveBtnHandler(new RemoveBtnHandler());
		smp.addResetBtnHandler(new ResetBtnHandler());
		smp.addSubmitBtnHandler(new SubmitBtnHandler());
		
		//attach event handlers for the buttons in the "Reserve Modules" pane
		rmp.addReserveAddBtnHandler(new ReserveAddBtnHandler());
		rmp.addReserveRemoveBtnHandler(new ReserveRemoveBtnHandler());
		rmp.addConfirmBtnHandler(new ConfirmBtnHandler());
		
		//attach an event handler to save the student overview in the "Overview Selection" pane
		osp.addSaveOverviewBtnHandler(new SaveOverviewBtnHandler());
		
		//attach additional menu bar handlers: About, Save Student Data and Load Student Data
		mstmb.addAboutHandler(e -> alertDialogBuilder(AlertType.INFORMATION, "Information Dialog", null, 
				"Module Chooser v2.0\nFinal Year Module Selection Tool"));
		mstmb.addSaveHandler(new SaveHandler());
		mstmb.addLoadHandler(new LoadHandler());
		
		
	}
	
	//event handler (currently empty), which can be used for creating a profile
	private class CreateStudentProfileHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			// Retrieve all input data entered by the student
			String studentPnumber = cspp.getStudentPnumber();
			Name studentName = cspp.getStudentName();
			String studentEmail = cspp.getStudentEmail();
			LocalDate studentDate = cspp.getStudentDate();
			Course studentCourse = cspp.getSelectedCourse();
			
			
			// Validates that all fields are filled and shows an error if not
			if (studentPnumber.isBlank() || studentName.getFirstName().isBlank() || studentName.getFamilyName().isBlank() 
					|| studentEmail.isBlank() || studentDate == null) {
				alertDialogBuilder(AlertType.ERROR, "Missing Information", null, "All fields must be filled!");
			} 
			// Validates that the email address provided is valid and shows an error if not
			else if (!studentEmail.contains("@")) {
				alertDialogBuilder(AlertType.ERROR, "Invalid Email", null,  "Please enter a valid email address containing '@' and try again!");
			}
			// Populates the model with the user provided data
			else {
				model.setStudentPnumber(studentPnumber);
				model.setStudentName(studentName);
				model.setStudentEmail(studentEmail);
				model.setSubmissionDate(studentDate);
				model.setStudentCourse(studentCourse);
				
				// Using the custom helper method (defined at bottom) to set modules based on the chosen course
				// and then switches tabs
				setToDefault();
				
				view.changeTab(1);
			}
			
		}
	}
	
	
	private class AddBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			Module selectedModule = smp.getUnselectedB3_4ModulesLV().getSelectionModel().getSelectedItem();
			
			ObservableList<Module> selectedBlock3_4ModulesOL = smp.getSelectedB3_4Modules();
			ObservableList<Module> unselectedBlock3_4ModulesOL = smp.getUnselectedB3_4Modules();
			
			if (selectedModule != null) {
				selectedBlock3_4ModulesOL.add(selectedModule);
				unselectedBlock3_4ModulesOL.remove(selectedModule);
				
				// Sorting modules so they appear in order after add/remove actions with the help of a newly created 
				// helper method (defined at bottom)
				sortAllModuleObservableLists();
				
				String currentCredits = smp.getTxtCredits();
				
				// Updates total credits after adding this module
				smp.setTxtCredits(String.valueOf(Integer.parseInt(currentCredits) + selectedModule.getModuleCredits()));
			}

			// CLearing all selections using a custom helper method (defined at bottom) to prevent accidental 
			// additions or removals
			clearAllSelections();
			
		}
		
	}
	
	
	private class RemoveBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			Module selectedModule = smp.getSelectedB3_4ModulesLV().getSelectionModel().getSelectedItem();
			
			ObservableList<Module> selectedBlock3_4ModulesOL = smp.getSelectedB3_4Modules();
			ObservableList<Module> unselectedBlock3_4ModulesOL = smp.getUnselectedB3_4Modules();
			
			
			if (selectedModule != null && !selectedModule.isMandatory()) {
				selectedBlock3_4ModulesOL.remove(selectedModule);
				unselectedBlock3_4ModulesOL.add(selectedModule);
				
				sortAllModuleObservableLists();
				
				String currentCredits = smp.getTxtCredits();
				
				// Updates total credits after removing the selected module
				smp.setTxtCredits(String.valueOf(Integer.parseInt(currentCredits) - selectedModule.getModuleCredits()));
			}
			
			// Shows an error if the user tries to remove a mandatory module
			if (selectedModule != null && selectedModule.isMandatory()) {
				alertDialogBuilder(AlertType.ERROR, "Selection Error", null, "Cannot remove a mandatory module!");
			}
			
			clearAllSelections();
			
		}
	}
	
	
	private class ResetBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			// Re-populating observable lists with default course specific modules using the newly created custom 
			// helper method (defined at bottom)
			// This method also clears all existing ObservableLists internally so no need to clear them here separately
			setToDefault();
		}
	}
	
	
	private class SubmitBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			ObservableList<Module> selectedBlock1ModulesOL = smp.getSelectedB1Modules();
			ObservableList<Module> selectedBlock2ModulesOL = smp.getSelectedB2Modules();
			ObservableList<Module> selectedBlock3_4ModulesOL = smp.getSelectedB3_4Modules();
			ObservableList<Module> unselectedBlock3_4ModulesOL = smp.getUnselectedB3_4Modules();
			
			ObservableList<Module> reserveUnselectedBlock3_4ModulesOL = rmp.getUnselectedReservedB3_4Modules();
			
			if (smp.getTxtCredits().equals("120")) {
				// Adding all selected modules to the model
				for (Module m: selectedBlock1ModulesOL) {
					model.addSelectedModule(m);
				}
				
				for (Module m: selectedBlock2ModulesOL) {
					model.addSelectedModule(m);
				}
				
				for (Module m: selectedBlock3_4ModulesOL) {
					model.addSelectedModule(m);
				}
				
				// Passes remaining (unselected) modules to the reserve modules tab and then switches tabs
				for (Module m: unselectedBlock3_4ModulesOL) {
					reserveUnselectedBlock3_4ModulesOL.add(m);
				}
				
				view.changeTab(2);
			
				// Presents an error in case a user tries to submit modules which don't total to 120 credits
			} else {
				alertDialogBuilder(AlertType.ERROR, "Submission Error", null, "Need to select 120 credits!");
			}
			
		}
	}
	
	
	private class ReserveAddBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			ObservableList<Module> reserveUnselectedBlock3_4ModulesOL = rmp.getUnselectedReservedB3_4Modules();
			ObservableList<Module> reservedBlock3_4ModulesOL = rmp.getReservedB3_4Modules();
			
			Module selectedModule = rmp.getUnselectedReservedB3_4ModulesLV().getSelectionModel().getSelectedItem();
			
			// Moves the selected module to the reserved observable list if one is selected 
			if (selectedModule != null) {
				reservedBlock3_4ModulesOL.add(selectedModule);
				reserveUnselectedBlock3_4ModulesOL.remove(selectedModule);
				
				sortAllModuleObservableLists();
				
			}
			
			clearAllSelections();
			
		}
	}
	
	
	private class ReserveRemoveBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			ObservableList<Module> reserveUnselectedBlock3_4ModulesOL = rmp.getUnselectedReservedB3_4Modules();
			ObservableList<Module> reservedBlock3_4ModulesOL = rmp.getReservedB3_4Modules();
			
			Module selectedModule = rmp.getReservedB3_4ModulesLV().getSelectionModel().getSelectedItem();
			
			// Removes the selected module from the reserved observable list and moves it back to the unselected
			// observable list
			if (selectedModule != null) {
				reservedBlock3_4ModulesOL.remove(selectedModule);
				reserveUnselectedBlock3_4ModulesOL.add(selectedModule);
				
				sortAllModuleObservableLists();
			}
			
			clearAllSelections();
			
		}
	}
	
	
	private class ConfirmBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			ObservableList<Module> reservedBlock3_4ModulesOL = rmp.getReservedB3_4Modules();
			
			Set<Module> selectedModulesSet = model.getAllSelectedModules();
			Set<Module> reservedModulesSet = model.getAllReservedModules();
			
			// Converts the selected modules Set into a List so it can be sorted.
			// This is being done as Sets can't be sorted directly and the current Set uses
			// the default Module ordering defined in its compareTo() method and I wish to sort it in a custom order
			// The reserved modules Set isn't converted to a list since it contains only one module
			List<Module> orderedSelectedModulesList = new ArrayList<Module>(selectedModulesSet);
			
			// Sorts the selected modules by block (run plan), then by mandatory status
			// '!' is used so mandatory modules (true) appear before non-mandatory (false) to maintain overall
			// neatness and consistency
			orderedSelectedModulesList.sort(Comparator
					.comparing((Module m) -> m.getRunPlan())
					.thenComparing((Module m) -> !m.isMandatory()));
			
	
			// Gets text areas from the overview tab
			TextArea studentProfile = osp.getTxtProfile();
			TextArea selectedModules = osp.getTxtSelectedModules();
			TextArea reservedModules = osp.getTxtReservedModules();
			
			// Adds the reserved modules to the model and updates the overview only if exactly one optional module is reserved
			if (reservedBlock3_4ModulesOL.size() == 1) {
				
				for (Module m: reservedBlock3_4ModulesOL) {
					model.addReservedModule(m);
				}

				
				// Displays student profile information in a custom format
				studentProfile.setText("Name: " + model.getStudentName().getFullName() + "\n"
						+ "PNo: " + model.getStudentPnumber() + "\n"
						+ "Email: " + model.getStudentEmail() + "\n"
						+ "Date: " + model.getSubmissionDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))+ "\n"
						+ "Course: " + model.getStudentCourse());
				
				
				// Displays selected and reserved modules in a custom format using the newly created helper method 
				// 'toCustomString' (defined at bottom)
				selectedModules.setText("Selected Modules\n=========\n" + toCustomString(orderedSelectedModulesList));
				
				reservedModules.setText("Reserved Modules\n=========\n" + toCustomString(reservedModulesSet));
				
				// Switches to the overview selection tab
				view.changeTab(3);
				
			} else {
				// Shows an error alert if the user does not reserve exactly one optional module
				alertDialogBuilder(AlertType.ERROR, "Selection Error", null, "Need to reserve exactly one optional module!");
			}
			
			
		}
	}
	
	
	private class SaveOverviewBtnHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			TextArea studentProfile = osp.getTxtProfile();
			TextArea selectedModules = osp.getTxtSelectedModules();
			TextArea reservedModules = osp.getTxtReservedModules();
			
			// Building a single text block containing the student's profile, selected modules
			// and reserved modules. This is what will be saved to the text file. 
			String studentOverview = studentProfile.getText() + "\n\n\n" 
			+ selectedModules.getText() + "\n"
			+ reservedModules.getText();
			
			// Opens a file chooser so the user can pick where to save the text file
			FileChooser fileChooser = new FileChooser();
			File file = fileChooser.showSaveDialog(null);
			if (file != null) {
				try {
					// Writes the overview text directly to the chosen file
					Files.writeString(file.toPath(), studentOverview);
				} catch (IOException e1) {
					System.out.println("Error saving.");
				}
			}
		}
	}
	
	// Note: Related classes in the model have been slightly updated to implement Serializable to allow 
	// the use of ObjectOutputStream and ObjectInputStream for the save and load event handlers
	
	private class SaveHandler implements EventHandler<ActionEvent> {
		// Saves the current student profile data to a .dat file
		// Note: This will only save successfully if the "Create Profile" button has been clicked first
		// so that the model is populated with the user's data
		public void handle(ActionEvent e) {
			
			try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("studentProfileObj.dat"));) {
				
				// Writing the entire model to the file
				oos.writeObject(model);
				
				oos.flush();
				
				alertDialogBuilder(AlertType.INFORMATION, "Information Dialog", "Save Success", "Student Profile saved to studentProfileObj.dat");
				
				oos.close();
			}
			catch (IOException ioExcep) {
				System.out.println("Error Saving");
			}
		}
	}
	
	
	private class LoadHandler implements EventHandler<ActionEvent> {
		// Loads the student profile from the previously saved .dat file 
		// Note: Only student profile data is restored and modules are not automatically restored so the modules
		// will need to be reselected after loading
		public void handle(ActionEvent e) {
			
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("studentProfileObj.dat"));) {
				
				// Reading the saved model from the file
				StudentProfile sp = (StudentProfile) ois.readObject();
				
				// Updating the Create Profile pane with the loaded data
				cspp.setSelectedCourse(sp.getStudentCourse());
				cspp.setStudentPnumber(sp.getStudentPnumber());
				cspp.setStudentName(sp.getStudentName());
				cspp.setStudentEmail(sp.getStudentEmail());
				cspp.setStudentDate(sp.getSubmissionDate());
				
				ois.close();
			}
			catch (IOException ioExcep) {
				System.out.println("Error Loading");
			}
			catch (ClassNotFoundException c) {
				System.out.println("Class Not Found");
			}
			
			alertDialogBuilder(AlertType.INFORMATION, "Information Dialog", "Load Success", "Student Profile loaded from studentProfileObj.dat");
		}
	}

	
	// Helper method to reset all ListViews in the "Select Modules" tab back to their default state.
	// This avoids repeating the same setup logic in both the CreateProfileHandler and ResetBtnHandler.
	private void setToDefault() {
		
		// Stores the course currently selected by the user (Computer Science or Software Engineering)
		Course selectedCourse = cspp.getSelectedCourse();

		// Storing all modules belonging to the selected course
		Collection<Module> modulesOnCourse = selectedCourse.getAllModulesOnCourse();

		// Temporary collections used to group modules by block and mandatory status
		Collection<Module> block1ModulesCollection = new ArrayList<>();
		Collection<Module> block2ModulesCollection = new ArrayList<>();
		Collection<Module> selectedBlock3_4ModulesCollection = new ArrayList<>();
		Collection<Module> unselectedBlock3_4ModulesCollection = new ArrayList<>();

		// Getting references to the ObservableLists already defined in the "Selected Modules" pane
		// These lists will be updated with modules from the selected course
		ObservableList<Module> selectedBlock1ModulesOL = smp.getSelectedB1Modules();
		ObservableList<Module> selectedBlock2ModulesOL = smp.getSelectedB2Modules();
		ObservableList<Module> selectedBlock3_4ModulesOL = smp.getSelectedB3_4Modules();
		ObservableList<Module> unselectedBlock3_4ModulesOL = smp.getUnselectedB3_4Modules();

		// Clears all existing UI lists. This is being done so that in case a user inputs the wrong course and decides to 
		// change it the lists will be cleared so they can be re-populated with the new selected course's modules or else 
		// all the modules of the previously selected course will be added onto it
		selectedBlock1ModulesOL.clear();
		selectedBlock2ModulesOL.clear();
		selectedBlock3_4ModulesOL.clear();
		unselectedBlock3_4ModulesOL.clear();
		
		// Sets default credits value to 90 credits as the credits for all mandatory modules for each block totals to this amount
		smp.setTxtCredits("90");

		// Distributes all modules into the correct collections based on their block and whether
		// they are mandatory or optional
		for (Module m: modulesOnCourse) {

			if (m.getRunPlan() == Block.BLOCK_1) {
				block1ModulesCollection.add(m);

			} else if (m.getRunPlan() == Block.BLOCK_2) {
				block2ModulesCollection.add(m);

			} else if (m.getRunPlan() == Block.BLOCK_3_4 && m.isMandatory()) {
				selectedBlock3_4ModulesCollection.add(m);

			} else if (m.getRunPlan() == Block.BLOCK_3_4 && !m.isMandatory()) {
				unselectedBlock3_4ModulesCollection.add(m);

			}

		}

		// Populates the ObservableLists for the UI with the collected modules
		selectedBlock1ModulesOL.addAll(block1ModulesCollection);
		selectedBlock2ModulesOL.addAll(block2ModulesCollection);
		selectedBlock3_4ModulesOL.addAll(selectedBlock3_4ModulesCollection);
		unselectedBlock3_4ModulesOL.addAll(unselectedBlock3_4ModulesCollection);

		// Sorts the Block 3/4 lists so they appear in a consistent order in the UI.
		// This is done with the help of a newly created helper method (defined at bottom)
		sortAllModuleObservableLists();
	}
	
	
	// Helper method to format a collection of Module objects into a readable multi-line
	// string. This formatted text is displayed in the Overview tab
	// The method uses Collection as a parameter so it can accept both Lists and Sets of Module objects
	private String toCustomString(Collection<Module> modulesCollection) {
		
		String mandatoryYesOrNo = "";
		String blockInfo = "";
		String ModulesInfo = "";
		
		for (Module m: modulesCollection) {
			
			// Creating a readable mandatory flag
			if (m.isMandatory()) {
				mandatoryYesOrNo = "yes";
			} else {
				mandatoryYesOrNo = "no"; 
			}
			
			// Creating a readable block label
			if (m.getRunPlan() == Block.BLOCK_1) {
				blockInfo = "Block 1";
			} else if (m.getRunPlan() == Block.BLOCK_2) {
				blockInfo = "Block 2";
			} else if (m.getRunPlan() == Block.BLOCK_3_4) {
				blockInfo = "Block 3/4";
			}
			
			// Appends module info to the final string
			ModulesInfo += "Module code: " + m.getModuleCode()
			+ ", Module name: " + m.getModuleName()
			+ "\nCredits: " + m.getModuleCredits()
			+ ", Mandatory on your course? " + mandatoryYesOrNo
			+ ", Block: " + blockInfo + "\n\n";
		}
		
		return ModulesInfo;
	}
	
	
	// Helper method to clear all selections in the list views where users make module choices
	private void clearAllSelections() {
		smp.getUnselectedB3_4ModulesLV().getSelectionModel().clearSelection();
		smp.getSelectedB3_4ModulesLV().getSelectionModel().clearSelection();
		rmp.getUnselectedReservedB3_4ModulesLV().getSelectionModel().clearSelection();
		rmp.getReservedB3_4ModulesLV().getSelectionModel().clearSelection();
	}
	
	// Helper method that sorts all module observable lists in ascending order using the Module class's compareTo method
	// (primarily by Module code)
	// This keeps UI list views organized especially after any add/remove operations
	private void sortAllModuleObservableLists() {
		FXCollections.sort(smp.getUnselectedB3_4Modules());
		FXCollections.sort(smp.getSelectedB3_4Modules());
		FXCollections.sort(rmp.getUnselectedReservedB3_4Modules());
		FXCollections.sort(rmp.getReservedB3_4Modules());
	}


	// Helper method to build alert dialogs
	private void alertDialogBuilder(AlertType type, String title, String header, String content) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(content);
		alert.showAndWait();
	}


	//helper method - generates modules and course data and returns courses within an array
	private Course[] generateAndGetCourses() {
		Module ctec3701 = new Module("CTEC3701", "Software Development: Methods & Standards", 30, true, Block.BLOCK_1);

		Module ctec3702 = new Module("CTEC3702", "Big Data and Machine Learning", 30, true, Block.BLOCK_2);
		Module ctec3703 = new Module("CTEC3703", "Mobile App Development and Big Data", 30, true, Block.BLOCK_2);

		Module ctec3451 = new Module("CTEC3451", "Development Project", 30, true, Block.BLOCK_3_4);

		Module ctec3704 = new Module("CTEC3704", "Functional Programming", 30, false, Block.BLOCK_3_4);
		Module ctec3705 = new Module("CTEC3705", "Advanced Web Development", 30, false, Block.BLOCK_3_4);

		Module imat3711 = new Module("IMAT3711", "Privacy and Data Protection", 30, false, Block.BLOCK_3_4);
		Module imat3722 = new Module("IMAT3722", "Fuzzy Logic and Inference Systems", 30, false, Block.BLOCK_3_4);

		Module ctec3706 = new Module("CTEC3706", "Embedded Systems and IoT", 30, false, Block.BLOCK_3_4);


		Course compSci = new Course("Computer Science");
		compSci.addModule(ctec3701);
		compSci.addModule(ctec3702);
		compSci.addModule(ctec3451);
		compSci.addModule(ctec3704);
		compSci.addModule(ctec3705);
		compSci.addModule(imat3711);
		compSci.addModule(imat3722);

		Course softEng = new Course("Software Engineering");
		softEng.addModule(ctec3701);
		softEng.addModule(ctec3703);
		softEng.addModule(ctec3451);
		softEng.addModule(ctec3704);
		softEng.addModule(ctec3705);
		softEng.addModule(ctec3706);

		Course[] courses = new Course[2];
		courses[0] = compSci;
		courses[1] = softEng;

		return courses;
	}
	
}
