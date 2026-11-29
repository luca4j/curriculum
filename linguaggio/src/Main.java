import javax.swing.*;
import java.awt.*;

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

class Window extends JPanel {
    final Shape[] shapes;

    Window(Shape[] shapes) {
        this.shapes = shapes;
        setPreferredSize(new Dimension(520, 240));
        setBackground(Color.WHITE);
    }

    static void show(Shape[] shapes) {
        JFrame frame = new JFrame("Forme");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Window(shapes));
        frame.pack();
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Painter painter = new SwingPainter(g);
        for (Shape shape : shapes) {
            shape.draw(painter);
        }
    }
}

class SwingPainter implements Painter {
    Graphics g;

    SwingPainter(Graphics g) {
        this.g = g;
    }

    public void paint(Circle shape) {
        g.setColor(Color.BLUE);
        g.fillOval(shape.x, shape.y, shape.size, shape.size);
    }

    public void paint(Square shape) {
        g.setColor(Color.GREEN);
        g.fillRect(shape.x, shape.y, shape.size, shape.size);
    }

    public void paint(Triangle shape) {
        g.setColor(Color.RED);
        int[] xs = {shape.x, shape.x + shape.size / 2, shape.x + shape.size};
        int[] ys = {shape.y + shape.size, shape.y, shape.y + shape.size};
        g.fillPolygon(xs, ys, 3);
    }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle(200, 60, 120);
        shapes[1] = new Square(360, 60, 120);
        shapes[2] = new Triangle(40, 60, 120);

        Painter painter = new ColoredPainter();
        for (Shape shape : shapes) {
            shape.draw(painter);
        }

        Window.show(shapes);
    }
}