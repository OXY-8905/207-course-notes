/**
 * Represents a two-dimensional rectangle with a width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a new rectangle with the specified width and height.
     *
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area of this rectangle.
     *
     * @return the area of the rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the scaling factor applied to both width and height
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Checks whether this rectangle has a strictly larger area than another rectangle.
     *
     * @param other the rectangle to compare against
     * @return true if this rectangle's area is greater than the other's area, false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        if (area() > other.area()) {
            return true;
        } else {
            return false;
        }
    }
}