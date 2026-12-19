import java.util.Locale;

// 接口约定所有图形都能计算周长和面积。
interface ShapeMetrics {
    double getPerimeter();
    double getArea();
}

// 抽象父类保存图形的名称，将具体计算留给子类。
abstract class PlaneShape implements ShapeMetrics {
    private final String name;

    protected PlaneShape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class RectangleShape extends PlaneShape {
    private final double width;
    private final double height;

    public RectangleShape(double width, double height) {
        super("矩形");
        this.width = width;
        this.height = height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class CircleShape extends PlaneShape {
    private final double radius;

    public CircleShape(double radius) {
        super("圆形");
        this.radius = radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

public class ShapeMetricsDemo {
    public static void main(String[] args) {
        PlaneShape[] shapes = {new RectangleShape(5, 4), new CircleShape(3)};
        for (PlaneShape shape : shapes) {
            // 同样的方法调用会执行实际图形对应的计算。
            System.out.printf(Locale.ROOT, "%s：周长 %.2f，面积 %.2f%n",
                    shape.getName(), shape.getPerimeter(), shape.getArea());
        }
    }
}
