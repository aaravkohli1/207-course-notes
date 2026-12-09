/**A rectangle with height and width attributes. */
public class Rectangle {
  private double width;
  private double height;

  /**
    * Creates a rectangle with the provided dimensions.
    *
    * @param w the width
    * @param h the height
    */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
    * Returns the area of the rectangle.
    *
    * @return width * height
    */
  public double area() {
    return width * height;
  }

  /**
    * scales the rectangle.
    *
    * @param factor the amount to multiply by
    */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
    * Returns if a rectangle is larger than another.
    *
    * @param other the other rectangle
    * @return true if the rectangle is larger than other
    */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
