/**
 * Project: design-crochet (v3.1.2)
 * Lead Developer: Michaela
 * Objective: 3D Geometry to Crochet Pattern Slicing Engine
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.stage.Stage;

public class DesignCrochetApp extends Application {

    private Sphere crochetModel;
    private TextArea patternDisplay;

    @Override
    public void start(Stage primaryStage) {
        // 1. Initialize 3D Model (The "Design" stage)
        crochetModel = new Sphere(50); // Initial view size
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.HOTPINK); // Michaela's signature color
        crochetModel.setMaterial(material);

        // 2. UI Controls (The "Tinkercad" style interface)
        Label radiusLabel = new Label("Radius (cm):");
        Slider radiusSlider = new Slider(1, 15, 5); // From 1cm to 15cm
        radiusSlider.setShowTickLabels(true);
        radiusSlider.setShowTickMarks(true);

        Button generateBtn = new Button("Analyze & Generate Pattern");
        patternDisplay = new TextArea();
        patternDisplay.setEditable(false);
        patternDisplay.setPromptText("Pattern data will appear here after analysis...");

        // 3. Setup 3D Viewport
        Group root3D = new Group(crochetModel);
        // SubScene for the 3D space
        SubScene subScene = new SubScene(root3D, 400, 300, true, SceneAntialiasing.BALANCED);
        subScene.setFill(Color.ALICEBLUE);
        
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-400); // Camera distance
        subScene.setCamera(camera);

        // 4. Action: Logic for Slicing the 3D Model
        generateBtn.setOnAction(e -> {
            double r = radiusSlider.getValue();
            generatePattern(r);
        });

        // 5. Layout Setup
        VBox controls = new VBox(10, radiusLabel, radiusSlider, generateBtn, patternDisplay);
        controls.setPadding(new Insets(15));
        
        HBox mainLayout = new HBox(20, subScene, controls);
        Scene scene = new Scene(mainLayout, 850, 500);

        primaryStage.setTitle("design-crochet v3.1.2 | Developer: Michaela");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * The Slicing Algorithm: Converts 3D volume into crochet rows
     */
    private void generatePattern(double r) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Analysis Report: Sphere --- \n");
        sb.append("Target Radius: ").append(String.format("%.1f", r)).append(" cm\n\n");
        
        // Settings: Stitch and Row Gauges (Michaela's data)
        double stitchGauge = 2.5; // Stitches per 1cm
        double rowGauge = 2.0;    // Rows per 1cm
        int totalRows = (int) (r * 2 * rowGauge);

        for (int i = 0; i <= totalRows; i++) {
            // Find Z coordinate from -r to +r
            double z = -r + (i / rowGauge);
            
            // Calculate slice radius: sqrt(R^2 - z^2)
            double rowRadius = Math.sqrt(Math.pow(r, 2) - Math.pow(z, 2));
            if (Double.isNaN(rowRadius)) rowRadius = 0;
