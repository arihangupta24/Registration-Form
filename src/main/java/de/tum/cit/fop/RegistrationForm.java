package de.tum.cit.fop;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.time.LocalDate;

public class RegistrationForm extends Application {
    private GridPane gridPane;
    private TextField firstName;
    private TextField lastName;
    private TextField emailAddress;
    private TextField phoneNumber;
    private TextField university;
    private DatePicker birthday;
    private ComboBox<String> role;
    private Button submitButton;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Registration Form");

        // Create the registration form grid pane
        createRegistrationFormPane();
        // Add UI controls to the registration form grid pane
        addUIControls();
        // Add Button
        addButton();
        // Create a scene with registration form grid pane as the root node
        Scene scene = new Scene(gridPane, 800, 500);
        // Set the scene in primary stage
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void createRegistrationFormPane() {
        this.gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setPadding(new Insets(40, 40, 40, 40));
        gridPane.setHgap(10);
        gridPane.setVgap(10);
    }

    private void addUIControls() {
        Label headerLabel = new Label("Sign-up Form");
        gridPane.add(headerLabel, 1, 0, 2, 1);
        GridPane.setHalignment(headerLabel, HPos.CENTER);
        GridPane.setMargin(headerLabel, new Insets(20, 0, 20, 0));

        // First Name
        Label firstNameLabel = new Label("First Name : ");
        gridPane.add(firstNameLabel, 0, 1);
        firstName = new TextField();
        firstName.setPrefHeight(40);
        gridPane.add(firstName, 1, 1);

        // Last Name
        Label lastNameLabel = new Label("Last Name : ");
        gridPane.add(lastNameLabel, 0, 2);
        lastName = new TextField();
        lastName.setPrefHeight(40);
        gridPane.add(lastName, 1, 2);

        // Email Address
        Label emailLabel = new Label("Email Address : ");
        gridPane.add(emailLabel, 0, 3);
        emailAddress = new TextField();
        emailAddress.setPrefHeight(40);
        gridPane.add(emailAddress, 1, 3);

        // Phone Number
        Label phoneLabel = new Label("Phone Number : ");
        gridPane.add(phoneLabel, 0, 4);
        phoneNumber = new TextField();
        phoneNumber.setPrefHeight(40);
        gridPane.add(phoneNumber, 1, 4);

        // Birthday
        Label birthdayLabel = new Label("Birthday : ");
        gridPane.add(birthdayLabel, 0, 5);
        birthday = new DatePicker();
        birthday.setPrefHeight(40);
        gridPane.add(birthday, 1, 5);

        // Role
        Label roleLabel = new Label("Role : ");
        gridPane.add(roleLabel, 0, 6);
        role = new ComboBox<>();
        role.getItems().addAll("Bachelors", "Masters", "Employee");
        role.setPromptText("Select Role");
        role.setPrefHeight(40);
        gridPane.add(role, 1, 6);

        // University
        Label universityLabel = new Label("University : ");
        gridPane.add(universityLabel, 0, 7);
        university = new TextField();
        university.setPrefHeight(40);
        gridPane.add(university, 1, 7);
    }

    private void addButton() {
        submitButton = new Button("Sign-up");
        submitButton.setPrefHeight(40);
        submitButton.setDefaultButton(true);
        submitButton.setPrefWidth(100);

        // Style the button
        submitButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");

        gridPane.add(submitButton, 1, 8, 2, 1);
        GridPane.setHalignment(submitButton, HPos.CENTER);
        GridPane.setMargin(submitButton, new Insets(20, 0, 20, 0));
        setButtonBehavior();
    }

    private void setButtonBehavior() {
        submitButton.setOnAction(event -> {
            if (isFormValid()) {
                showAlert(Alert.AlertType.CONFIRMATION, "Registration successful!");
            }
        });
    }

    private boolean isFormValid() {
        boolean isValid = true;

        // Reset styles for all fields
        resetFieldStyles();

        if (firstName.getText().isEmpty()) {
            highlightField(firstName);
            showAlert(Alert.AlertType.ERROR, "Please enter your first name");
            isValid = false;
        }

        if (lastName.getText().isEmpty()) {
            highlightField(lastName);
            showAlert(Alert.AlertType.ERROR, "Please enter your last name");
            isValid = false;
        }

        if (emailAddress.getText().isEmpty() || !emailAddress.getText().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            highlightField(emailAddress);
            showAlert(Alert.AlertType.ERROR, "Please enter a valid email address");
            isValid = false;
        }

        if (phoneNumber.getText().isEmpty() || !phoneNumber.getText().matches("\\d+")) {
            highlightField(phoneNumber);
            showAlert(Alert.AlertType.ERROR, "Please enter a valid phone number (numeric only)");
            isValid = false;
        }

        if (birthday.getValue() == null || birthday.getValue().isAfter(LocalDate.now())) {
            highlightField(birthday.getEditor());
            showAlert(Alert.AlertType.ERROR, "Please select a valid date of birth");
            isValid = false;
        }

        if (role.getValue() == null) {
            highlightField(role);
            showAlert(Alert.AlertType.ERROR, "Please select your role");
            isValid = false;
        }

        if (university.getText().isEmpty()) {
            highlightField(university);
            showAlert(Alert.AlertType.ERROR, "Please enter your university name");
            isValid = false;
        }

        return isValid;
    }

    private void highlightField(Control field) {
        field.setStyle("-fx-border-color: red; -fx-border-width: 2;");
    }

    private void resetFieldStyles() {
        firstName.setStyle(null);
        lastName.setStyle(null);
        emailAddress.setStyle(null);
        phoneNumber.setStyle(null);
        university.setStyle(null);
        birthday.getEditor().setStyle(null);
        role.setStyle(null);
    }

    private void showAlert(Alert.AlertType alertType, String message) {
        Alert alert = new Alert(alertType);
        if (alertType == Alert.AlertType.ERROR) {
            alert.setTitle("Form Error!");
        } else if (alertType == Alert.AlertType.CONFIRMATION) {
            alert.setTitle("Registration Successful!");
        }
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(gridPane.getScene().getWindow());
        alert.show();
    }
}
