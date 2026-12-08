public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a rectangle with the specified dimensions.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of the rectangle.
     *
     * @return the area of the rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the specified factor.
     *
     * @param factor the multiplier applied to both dimensions
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Determines if this Rectangle object has a greater area than other Rectangle object.
     *
     * @param other the rectangle to compare against
     * @return true if this rectangle has a greater area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
