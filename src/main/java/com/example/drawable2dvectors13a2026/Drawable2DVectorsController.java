package com.example.drawable2dvectors13a2026;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class Drawable2DVectorsController implements Initializable {
    public static final int SCALE = 45;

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

    public void handleDraw(ActionEvent actionEvent) {
        updateVectorsData();
        drawCanvas();
    }

    private void drawCanvas() {
        // Canvas-ból GraphicsContext-et kell készíteni
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // szélesség, magasság, origó, háttérszín
        int width = (int) canvas.getWidth();
        int height = (int) canvas.getHeight();
        int originX = width / 2;
        int originY = height / 2;
        Color backgroundColor = Color.web("#FAFAFA");

        // háttérszínnel kitöltés
        gc.clearRect(0, 0, width-1, height-1);
        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, width-1, height-1);

        // draw coordinate system grid
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(1);
        for (double x = originX % SCALE; x<width; x += SCALE) {
            gc.strokeLine(x, 0, x, height-1);
        }
        for (double y = originY % SCALE; y<height; y += SCALE) {
            gc.strokeLine(0, y, width-1, y);
        }
        // draw coordinate system axis
        gc.setStroke(Color.DARKGRAY);
        gc.setLineWidth(1.5);
        gc.strokeLine(0, height/2.0, width-1, height/2.0);
        gc.strokeLine(width/2.0, 0, width/2.0, height-1);

        // draw vectors
        vectorA.draw(gc, originX, originY, SCALE);
        vectorB.draw(gc, originX, originY, SCALE);

        gc.save();
    }

    private void updateVectorsData() {
        double ax = Double.parseDouble(axField.getText());
        double ay = Double.parseDouble(ayField.getText());
        vectorA.setX(ax);
        vectorA.setY(ay);

        double bx = Double.parseDouble(bxField.getText());
        double by = Double.parseDouble(byField.getText());
        vectorB.setX(bx);
        vectorB.setY(by);

        // TODO - update bottom label
    }

    public void handleDrawSum(ActionEvent actionEvent) {
        // TODO - implement handleDrawSum method
    }

    public void handleDrawDifference(ActionEvent actionEvent) {
        // TODO - implement handleDrawDifference method
    }
}