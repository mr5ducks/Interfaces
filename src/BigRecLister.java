import java.awt.Rectangle;
import java.util.ArrayList;
public class BigRecLister {
    public static void main(String[] args) {
    ArrayList<Rectangle> rectangles = new ArrayList<>();
    rectangles.add(new Rectangle(1, 1));
    rectangles.add(new Rectangle(2, 2));
    rectangles.add(new Rectangle(3, 3));
    rectangles.add(new Rectangle(4, 4));
    rectangles.add(new Rectangle(5, 5));
    rectangles.add(new Rectangle(6, 1));
    rectangles.add(new Rectangle(7, 2));
    rectangles.add(new Rectangle(2, 8));
    rectangles.add(new Rectangle(10, 1));
    rectangles.add(new Rectangle(3, 6));
    Filter filter = new BigRectangleFilter();
    System.out.println("Rectangles with perimeter > 10:");
    for (Rectangle r : rectangles) {
        if (filter.accept(r)) {
        double perimeter = 2 * (r.getWidth() + r.getHeight());
        System.out.println(r + " Perimeter: " + perimeter);
        }
        }
    }
}