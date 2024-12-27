package de.tum.cit.fop;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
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
    private ComboBox role;
    private Button submitButton;

    // Do NOT change anything here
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

    /**
     * This method is used to set up the GridPane that will be used in the GUI
     */
    // Do NOT change anything here
    private void createRegistrationFormPane() {
        // Instantiate a new Grid Pane
        this.gridPane = new GridPane();

        // Position the pane at the center of the screen, both vertically and horizontally
        gridPane.setAlignment(Pos.CENTER);

        // Set a padding on each side
        gridPane.setPadding(new Insets(40, 40, 40, 40));

        // Set the horizontal gap between columns
        gridPane.setHgap(10);

        // Set the vertical gap between rows
        gridPane.setVgap(10);
    }

    /**
     * This method is used to add all the necessary elements to the GUI. In order to achieve this, it will call the
     * different add methods from above.
     */
    private void addUIControls() {
        Label headerLabel = new Label("Sign-up Form");
        gridPane.add(headerLabel, 1, 0, 2, 1);
        GridPane.setHalignment(headerLabel, HPos.CENTER);
        GridPane.setMargin(headerLabel, new Insets(20, 0, 20, 0));

        // TODO: Task 5 - finish this method in order to add all UI control elements
        // Always follow this pattern: 1. Add label using addLabel
        // 2. Add the correct field
        // ! Make sure to save the return value in a suitable variable

        // TODO: add a label and initialize first name ˙⋆✮

        // TODO: add a label and initialize last name ˙⋆✮

        // TODO: add a label and initialize email ˙⋆✮

        // TODO: add a label and initialize phone number ˙⋆✮

        // TODO: add a label and initialize birthday ˙⋆✮

        // TODO: add a label and initialize the role ˙⋆✮

        // TODO: add a label and initialize university ˙⋆✮

    }

    private void addButton() {
        submitButton = new Button("Sign-up");
        submitButton.setPrefHeight(40);
        submitButton.setDefaultButton(true);
        submitButton.setPrefWidth(100);
        gridPane.add(submitButton, 1, 6, 2, 1);
        GridPane.setHalignment(submitButton, HPos.CENTER);
        GridPane.setMargin(submitButton, new Insets(20, 0, 20, 0));
        setButtonBehavior();
    }

    private void setButtonBehavior() {
        submitButton.setOnAction(event -> {
            // TODO: Implement functionality as described in the problem statement ᕙ( •̀ ᗜ •́ )ᕗ
        });
    }

    // Do not delete or modify the below methods.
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

    public void setFirstName(String text) {
        this.firstName.setText(text);
    }

    public void setLastName(String text) {
        this.lastName.setText(text);
    }

    public void setEmailAddress(String text) {
        this.emailAddress.setText(text);
    }

    public void setPhoneNumber(String text) {
        this.phoneNumber.setText(text);
    }

    public void setUniversity(String text) {
        this.university.setText(text);
    }

    public void setBirthday(LocalDate date) {
        this.birthday.setValue(date);
    }

    public void setBirthdayNull() {
        this.birthday.setValue(null);
    }

    public void setRole(Object value) {
        this.role.setValue(value);
    }

    public void setRoleNull() {
        this.role.setValue(null);
    }
}
