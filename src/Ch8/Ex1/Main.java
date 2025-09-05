package Ch8.Ex1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static <T extends Shape> void drawShapes(List<T> shapes) {
        for (Shape shape : shapes) {
            shape.draw();
        }
    }

    public static void main(String[] args) {
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());

        ArrayList<Circle> circles = new ArrayList<>();
        circles.add(new Circle());
        circles.add(new Circle());

        System.out.println("Drawing Rectangles:");
        drawShapes(rectangles);

        System.out.println("Drawing Circles:");
        drawShapes(circles);
    }
}
