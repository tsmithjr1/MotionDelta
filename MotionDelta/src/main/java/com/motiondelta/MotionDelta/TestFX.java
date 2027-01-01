package com.motiondelta.MotionDelta;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.image.ImageView;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.geometry.Insets;

// Initializes the JavaFX user interface for MotionDelta
public class TestFX extends Application {

	// Launches the JavaFX application
	public static void main(String[] args) {
		launch(args);

	}
	
	// Initializes the primary application window and its contents
	@Override
	public void start(Stage window) {
		window.setTitle("MotionDelta");
		
		// Creates the root layout container for the user interface
		BorderPane root = new BorderPane();
		
		// Creates the display area for the live camera feed
		ImageView cameraArea = new ImageView();
		
		// Sets the camera display width to 640 pixels
		cameraArea.setFitWidth(640);
		
		// Sets the camera display height to 360 pixels
		cameraArea.setFitHeight(360);
		
		// Preserves the camera feed's original aspect ratio
		cameraArea.setPreserveRatio(true);
		
		// Creates a container for the live camera feed display
		StackPane cameraDisplay = new StackPane();
		
		// Sets the preferred width of the camera display to 640 pixels
		cameraDisplay.setPrefWidth(640);
		
		// Sets the preferred height of the camera display to 360 pixels
		cameraDisplay.setPrefHeight(360);
		
		// Sets a dark grey background for the camera display
		cameraDisplay.setStyle("-fx-background-color : #2B2B2B;");
		
		// Adds the camera feed ImageView to the display container
		cameraDisplay.getChildren().add(cameraArea);
		
		
		// Creates a label that identifies the camera feed display area
		Label cameraFeedLabel = new Label();
		cameraFeedLabel.setText("Live Camera Feed");
		
		// Creates a label that displays the current camera status
		Label cameraStatusLabel = new Label();
		cameraStatusLabel.setText("Camera Status: Stopped");
		
		// Creates a container that groups the camera feed label and display area
		VBox cameraContainer = new VBox();
		
		// Centers the camera feed components horizontally at the top
		cameraContainer.setAlignment(Pos.TOP_CENTER);
	
		// Adds 15 pixels of spacing between the camera feed components
		cameraContainer.setSpacing(15);
		
		// Adds 20 pixels of padding around the camera container contents
		cameraContainer.setPadding(new Insets(20));
		
		// Adds the camera feed label, display area, and status label to the camera container
		cameraContainer.getChildren().addAll(cameraFeedLabel, cameraDisplay, cameraStatusLabel);
		
		// Creates the button used to start camera capture
		Button startButton = new Button();
		startButton.setText("Start");
		
		// Creates the button used to stop camera capture
		Button stopButton = new Button();
		stopButton.setText("Stop");
		
		// Creates a container that groups the start and stop buttons
		HBox buttonContainer = new HBox();
		
		// Centers the start and stop buttons
		buttonContainer.setAlignment(Pos.CENTER);
		
		// Adds spacing between the start and stop buttons
		buttonContainer.setSpacing(15);
		
		// Adds 20 pixels of padding around the button container contents
		buttonContainer.setPadding(new Insets(20));
		
		// Adds the start and stop buttons to the button container
		buttonContainer.getChildren().addAll(startButton, stopButton);
		
		// Places the camera container in the center of the application window
		root.setCenter(cameraContainer);
				
		// Places the button container at the bottom of the application window
		root.setBottom(buttonContainer);
	
		// Creates the scene with the initial window dimensions
		Scene scene = new Scene (root, 800, 500);
		
		// Sets the scene and displays the application window
		window.setScene(scene);
		window.show();
	
		
		
		
	}

}
