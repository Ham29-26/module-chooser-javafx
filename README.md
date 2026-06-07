# 🎓 Module Chooser System

A JavaFX desktop application that allows students to create a profile, select optional modules, choose a reserve module, and view an overview of their selections.

The project was developed using the MVC (Model-View-Controller) architecture and demonstrates GUI development, event handling, file handling, and object serialization in Java.

---

## 🚀 Features

### Student Profile
- Enter student details:
  - P Number
  - Name
  - Email Address
  - Submission Date
  - Course
- Create and store a student profile.

### Module Selection
- Display mandatory and optional modules.
- Add and remove optional modules.
- Automatic credit calculation.
- Validation to ensure the required number of credits is selected.

### Reserve Module Selection
- Select a reserve module from the remaining optional modules.
- Validation to ensure exactly one reserve module is chosen.

### Overview
- Display:
  - Student profile details
  - Selected modules
  - Reserved module
- Save the overview to a text file.

### Save and Load
- Save student profile data using object serialization.
- Load previously saved student profile data.

---

## 🛠 Technologies Used

- Java
- JavaFX
- MVC Architecture
- Collections Framework
  - Set
  - Map
  - ObservableList
- File Handling
- Object Serialization

---

## 📂 Project Structure

```text
Module Chooser
│
├── Main
│   └── ApplicationLoader.java
├── model
├── view
├── controller
└── ...
```

---

## ▶️ Running the Application

1. Clone or download the project.
2. Open the project in your Java IDE (e.g. Eclipse).
3. Ensure JavaFX is configured in the project.
4. Run:

```java
ApplicationLoader.java
```

5. The Module Chooser GUI will launch.

---

## 📚 What I Learned

This project helped me develop practical experience with:

- JavaFX GUI development
- Event-driven programming
- MVC design principles
- Object serialization
- File handling
- Working with collections and custom data models
- Input validation and user feedback

---

## 🔮 Future Improvements

Potential enhancements include:

- Saving and restoring module selections in addition to student profile data.
- Improved GUI styling using CSS.
- Enhanced validation and error handling.
- Exporting overview information in additional formats.

---

## 📄 Academic Project

This project was completed as part of the CTEC2710 Software Development module coursework.
