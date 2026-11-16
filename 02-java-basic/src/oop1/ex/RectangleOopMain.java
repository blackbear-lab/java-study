package oop1.ex;

public class RectangleOopMain {

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle();

        rectangle.height = 5;
        rectangle.width = 5;

        int area;
        int perimeter;
        boolean square;

        area = rectangle.calculateArea();
        System.out.println("넓이: " + area);

        perimeter = rectangle.calculatePerimeter();
        System.out.println("둘레길이: " + perimeter);

        square = rectangle.isSquare();
        System.out.println("정사각형 여부: " + square);


    }
}
