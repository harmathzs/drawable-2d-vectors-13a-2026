package com.example.drawable2dvectors13a2026;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class Drawable2DVectorsController implements Initializable {
    @FXML
    public Canvas canvas;

    @FXML
    public TextField axField;
    @FXML
    public TextField ayField;
    @FXML
    public TextField bxField;
    @FXML
    public TextField byField;

    public DrawableVector2D vectorA = new DrawableVector2D();
    public DrawableVector2D vectorB = new DrawableVector2D();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        double ax = Double.parseDouble(axField.getText());
        double ay = Double.parseDouble(ayField.getText());
        vectorA = new DrawableVector2D(ax, ay, Color.RED, "a");

        double bx = Double.parseDouble(bxField.getText());
        double by = Double.parseDouble(byField.getText());
        vectorB = new DrawableVector2D(bx, by, Color.BLUE, "b");
    }
}