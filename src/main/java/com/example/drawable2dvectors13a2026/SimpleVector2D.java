package com.example.drawable2dvectors13a2026;

public class SimpleVector2D implements ISimpleVector2D {
    private final double DELTA = 0.00001;

    private double x;
    private double y;

    @Override
    public String toString() {
        return String.format("(%.2f; %.2f)", getX(), getY());
    }

    /**
     * Returns the x-coordinate of the vector.
     *
     * @return the x-coordinate
     */
    @Override
    public double getX() {
        return x;
    }

    /**
     * Returns the y-coordinate of the vector.
     *
     * @return the y-coordinate
     */
    @Override
    public double getY() {
        return y;
    }

    /**
     * Sets the x-coordinate of the vector.
     *
     * @param x the new x-coordinate
     */
    @Override
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Sets the y-coordinate of the vector.
     *
     * @param y the new y-coordinate
     */
    @Override
    public void setY(double y) {
        this.y = y;
    }

    private void setAllCoordinates(double x, double y) {
        setX(x);
        setY(y);
    }

    public SimpleVector2D(double x, double y) {
        setAllCoordinates(x, y);
    }

    public SimpleVector2D() {
        setAllCoordinates(0, 0);
    }

    public ISimpleVector2D parse(String s) {
        String[] split = s.split(",");
        setX(Double.parseDouble(split[0].trim()));
        setY(Double.parseDouble(split[1].trim()));

        return this;
    }

    public SimpleVector2D(String s) {
        parse(s);
    }

    /**
     * Returns the length (magnitude) of the vector.
     *
     * @return the length of the vector
     */
    @Override
    public double length() {
        return Math.sqrt( getX()*getX() + getY()*getY() );
    }

    /**
     * Adds this vector to another vector and returns the result as a new vector.
     *
     * @param other the other vector
     * @return the sum of the two vectors
     */
    @Override
    public ISimpleVector2D add(ISimpleVector2D other) {
        setX(getX() + other.getX());
        setY(getY() + other.getY());
        return this;
    }

    /**
     * Subtracts another vector from this vector and returns the result as a new vector.
     *
     * @param other the other vector
     * @return the difference of the two vectors
     */
    @Override
    public ISimpleVector2D subtract(ISimpleVector2D other) {
        setX(getX() - other.getX());
        setY(getY() - other.getY());
        return this;
    }

    /**
     * Multiplies this vector by a scalar and returns the result as a new vector.
     *
     * @param scalar the scalar value
     * @return the scaled vector
     */
    @Override
    public ISimpleVector2D multiply(double scalar) {
        // TODO - implement multiply method
        return null;
    }

    /**
     * Divides this vector by a scalar and returns the result as a new vector.
     *
     * @param scalar the scalar value
     * @return the divided vector
     */
    @Override
    public ISimpleVector2D divide(double scalar) {
        if (scalar < DELTA) {
            throw new ArithmeticException("Division by zero!");
        }

        setX(getX()/scalar);
        setY(getY()/scalar);
        return this;
    }

    /**
     * Negates this vector and returns the result as a new vector.
     *
     * @return the negated vector
     */
    @Override
    public ISimpleVector2D negate() {
        // TODO - implement negate method
        return null;
    }

    /**
     * Normalizes this vector (makes it a unit vector) and returns the result as a new vector.
     *
     * @return the normalized vector
     */
    @Override
    public ISimpleVector2D normalize() {
        return divide(length()); // Math.abs() would be needed ...
    }

    /**
     * Computes the dot product (or scalar product) of this vector and another vector.
     *
     * @param other the other vector
     * @return the dot product
     */
    @Override
    public double dot(ISimpleVector2D other) {
        // TODO - implement dot method
        return 0;
    }

    /**
     * Computes the argument (angle with the positive x-axis) of this vector in radians.
     *
     * @return the argument of the vector
     */
    @Override
    public double arg() {
        // TODO - implement arg method
        return 0;
    }

    /**
     * Computes the angle between this vector and another vector in radians.
     *
     * @param other the other vector
     * @return the angle between the two vectors
     */
    @Override
    public double angleBetween(ISimpleVector2D other) {
        // TODO - implement angleBetween method
        return 0;
    }

    /**
     * Checks if this vector is a unit vector (length of 1).
     *
     * @return true if the vector is unitary, false otherwise
     */
    @Override
    public boolean isUnitary() {
        // TODO - implement isUnitary method
        return false;
    }

    /**
     * Checks if this vector is a zero vector (length of 0).
     *
     * @return true if the vector is zero, false otherwise
     */
    @Override
    public boolean isZero() {
        // TODO - implement isZero method
        return false;
    }

    /**
     * Checks if this vector is parallel to another vector.
     *
     * @param other the other vector
     * @return true if the vectors are parallel, false otherwise
     */
    @Override
    public boolean isParallelTo(ISimpleVector2D other) {
        // TODO - implement isParallelTo method
        return false;
    }

    /**
     * Checks if this vector is perpendicular to another vector.
     * (when the angle between them is 90°)
     *
     * @param other the other vector
     * @return true if the vectors are perpendicular, false otherwise
     */
    @Override
    public boolean isPerpendicularTo(ISimpleVector2D other) {
        // TODO - implement isPerpendicularTo method
        return false;
    }

    /**
     * Creates a clone of this vector.
     *
     * @return a new vector that is a clone of this vector
     */
    @Override
    public ISimpleVector2D clone() {
        // TODO - implement clone method
        return null;
    }

    /**
     * Creates a vector that is perpendicular to this vector.
     *
     * @return a new vector that is perpendicular to this vector
     */
    @Override
    public ISimpleVector2D perpendicular() {
        // TODO - implement perpendicular method
        return null;
    }

    /**
     * Factory method to create a new vector instance with the specified x and y coordinates.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @return a new vector instance
     * @implNote Then you can use the factory method to create a new vector instance with the specified x and y coordinates like .of(3, 4) to create a vector (3, 4).
     */
    static ISimpleVector2D of(double x, double y) {
        // TODO: Implement the factory method to create a new vector instance
        return null;
    }

    /**
     * Returns a singleton instance of the zero vector (0, 0).
     *
     * @return the zero vector
     */
    static ISimpleVector2D ZERO() {
        // The ZERO vector as a singleton instance
        return new SimpleVector2D();
    }

    /**
     * Returns a singleton instance of the i unit vector (1, 0).
     *
     * @return the unit vector
     */
    static ISimpleVector2D I() {
        // TODO: Implement the I vector as a singleton instance
        return null;
    }

    /**
     * Returns a singleton instance of the j unit vector (0, 1).
     *
     * @return the unit vector
     */
    static ISimpleVector2D J() {
        // TODO: Implement the J vector as a singleton instance
        return null;
    }
}
