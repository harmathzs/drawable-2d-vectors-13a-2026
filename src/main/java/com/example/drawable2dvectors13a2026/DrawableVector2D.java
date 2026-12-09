package com.example.drawable2dvectors13a2026;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class DrawableVector2D extends SimpleVector2D {
    private Color color;
    private String label;

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        if (color == null) {
            this.color = Color.BLACK;
        } else {
            this.color = color;
        }
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        if (label==null || label.isBlank())
        {
            this.label = "v";
        } else {
            this.label = label;
        }
    }

    public DrawableVector2D(double x, double y, Color color, String label) {
        super(x, y);
        setColor(color);
        setLabel(label);
    }

    public DrawableVector2D(Color color, String label) {
        super();
        setColor(color);
        setLabel(label);
    }

    public DrawableVector2D(String s, Color color, String label) {
        super(s);
        setColor(color);
        setLabel(label);
    }

    /**
     * Empty constructor creates zero vector.
     */
    public DrawableVector2D() {
        super();
        setColor(null);
        setLabel("0");
    }

    /**
     * Draws the vector from the origin to its endpoint.
     *
     * @param gc graphics context
     * @param originX screen x-coordinate of the origin
     * @param originY screen y-coordinate of the origin
     * @param scale pixels per coordinate unit
     */
    public void draw(
            GraphicsContext gc,
            double originX,
            double originY,
            double scale) {



        gc.setStroke(color);
        gc.setFill(color);
        gc.setLineWidth(2.5);

        // Vector body
        int endX = (int) (originX + getX() * Math.abs(scale));
        int endY = (int) (originY - getY() * Math.abs(scale));
        gc.strokeLine(originX, originY, endX, endY);

        // Arrowhead
        if (!isZero()) {
            double arrowLength = 12;
            double arrowAngle = Math.PI / 6;

            // double angle = arg(); // instead of arg:
            double angle = Math.atan2(endY - originY, endX - originX);

            double x1 = endX - arrowLength * Math.cos(angle - arrowAngle);
            double y1 = endY - arrowLength * Math.sin(angle - arrowAngle);
            double x2 = endX - arrowLength * Math.cos(angle + arrowAngle);
            double y2 = endY - arrowLength * Math.sin(angle + arrowAngle);

            gc.strokeLine(endX, endY, x1, y1);
            gc.strokeLine(endX, endY, x2, y2);

            // Label
            // gc.fillText(label, endX + 8, endY - 8);
        }



        gc.save();
    }
}
