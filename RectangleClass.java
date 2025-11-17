///5. Create a Rectangle class with length and width as fields and a method calculateArea). 
/// Demonstrate creating and using objects of t class//

class Rectangle {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }
}

public class RectangleClass {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle (10.5, 5.2);
        System.out.println("The area of the rectangle is " + rectangle.calculateArea());
    }
}

