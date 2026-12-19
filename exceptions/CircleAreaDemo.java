import java.util.Scanner;

// 负半径没有几何意义，用自定义异常说明原因。
class NegativeRadiusException extends Exception {
    public NegativeRadiusException(double radius) {
        super("半径不能为负数，当前值为 " + radius);
    }
}

class Circle {
    private final double radius; // 圆的半径

    public Circle(double radius) {
        this.radius = radius;
    }

    // 先检查半径，再计算面积，避免平方掩盖负号。
    public double area() throws NegativeRadiusException {
        if (radius < 0) {
            throw new NegativeRadiusException(radius);
        }
        return Math.PI * radius * radius;
    }
}

public class CircleAreaDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("请输入圆的半径：");
        try {
            Circle circle = new Circle(in.nextDouble());
            System.out.printf("圆的面积为 %.2f%n", circle.area());
        } catch (NegativeRadiusException e) {
            System.out.println(e.getMessage());
        }
    }
}
