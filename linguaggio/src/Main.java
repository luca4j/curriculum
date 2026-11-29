abstract class Shape {
    int x;
    int y;
    int size;

    Shape(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    abstract void draw(Painter painter);
}

class Circle extends Shape {
    Circle(int x, int y, int size) {
        super(x, y, size);
    }

    void draw(Painter painter) {
        painter.paint(this);
    }
}

class Square extends Shape {
    Square(int x, int y, int size) {
        super(x, y, size);
    }

    void draw(Painter painter) {
        painter.paint(this);
    }
}

class Triangle extends Shape {
    Triangle(int x, int y, int size) {
        super(x, y, size);
    }

    void draw(Painter painter) {
        painter.paint(this);
    }
}

interface Painter {
    void paint(Circle circle);

    void paint(Square square);

    void paint(Triangle triangle);
}

class ColoredPainter implements Painter {
    public void paint(Circle circle) {
        System.out.println("Colored circle");
    }

    public void paint(Square square) {
        System.out.println("Colored square");
    }

    public void paint(Triangle triangle) {
        System.out.println("Colored triangle");
    }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle(1, 1, 1);
        shapes[1] = new Square(1, 1, 1);
        shapes[2] = new Triangle(1, 1, 1);

        Painter painter = new ColoredPainter();
        for (Shape shape : shapes) {
            shape.draw(painter);
        }
    }
}