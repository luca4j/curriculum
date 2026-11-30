import javax.swing.*;
import java.awt.*;

sealed interface Shape permits Circle, Square, Triangle{
    void draw(Painter painter);
}

record Circle(int x, int y, int size) implements Shape {
    public void draw(Painter painter) {
        painter.paint(this);
    }
}

record Square(int x, int y, int size) implements Shape {
    public void draw(Painter painter) {
        painter.paint(this);
    }
}

record Triangle(int x, int y, int size) implements Shape {
    public void draw(Painter painter) {
        painter.paint(this);
    }
}

interface Painter {
    void paint(Shape shape);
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

    @Override
    public void paint(Shape shape) {
        switch (shape) {
            case Circle(int x, int y, int size) -> {
                g.setColor(Color.BLUE);
                g.fillOval(x, y, size, size);
            }
            case Square(int x, int y, int size) -> {
                g.setColor(Color.RED);
                g.fillRect(x, y, size, size);
            }
            case Triangle(int x, int y, int size) -> {
                g.setColor(Color.GREEN);
                int[] xs = {x, x + size / 2, x + size};
                int[] ys = {y + size, y, y + size};
                g.fillPolygon(xs, ys, 3);
            }
        }
    }
}

class ColoredPainter implements Painter {
    @Override
    public void paint(Shape shape) {
        switch (shape) {
            case Circle(int x, int y, int size) -> {
                System.out.println("Circle");
            }
            case Square(int x, int y, int size) -> {
                System.out.println("Square");
            }
            case Triangle(int x, int y, int size) -> {
                System.out.println("Triangle");
            }
        }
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