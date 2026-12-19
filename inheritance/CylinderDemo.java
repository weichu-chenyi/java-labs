// 圆类：保存圆心坐标和半径，计算圆的周长和面积。
class Circle {
    private double x, y; // 圆心坐标
    private double r;    // 圆的半径

    // 设置和获取圆心横坐标。
    public void setX(double x) {
        this.x = x;
    }
    public double getX() {
        return x;
    }

    // 设置和获取圆心纵坐标。
    public void setY(double y) {
        this.y = y;
    }
    public double getY() {
        return y;
    }

    // 设置和获取半径。
    public void setR(double r) {
        this.r = r;
    }
    public double getR() {
        return r;
    }

    public double getPerimeter() {
        return 2 * Math.PI * r;
    }
    public double getArea() {
        return Math.PI * r * r;
    }
}

// 圆柱体类：继承圆的属性和方法，增加高度、表面积和体积。
class Cylinder extends Circle {
    private double height; // 圆柱体的高度

    public void setHeight(double height) {
        this.height = height;
    }
    public double getHeight() {
        return height;
    }

    // 表面积为两个底面积加侧面积，侧面积为底面周长乘高度。
    public double getSurfaceArea() {
        return 2 * getArea() + getPerimeter() * height;
    }

    // 体积为底面积乘高度。
    public double getVolume() {
        return getArea() * height;
    }
}

// 主类：创建圆柱体对象，设置属性并输出计算结果。
public class CylinderDemo {
    public static void main(String[] args) {
        Cylinder cylinder = new Cylinder();
        cylinder.setX(1);
        cylinder.setY(2);
        cylinder.setR(3);
        cylinder.setHeight(5);
        System.out.println("底面圆心：(" + cylinder.getX()
                + ", " + cylinder.getY() + ")");
        System.out.println("底面半径：" + cylinder.getR());
        System.out.println("高度：" + cylinder.getHeight());
        System.out.printf("底面周长：%.2f%n", cylinder.getPerimeter());
        System.out.printf("底面面积：%.2f%n", cylinder.getArea());
        System.out.printf("表面积：%.2f%n", cylinder.getSurfaceArea());
        System.out.printf("体积：%.2f%n", cylinder.getVolume());
    }
}
