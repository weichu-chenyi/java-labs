// 体积接口：实现类提供自己的体积计算方法。
interface Volume {
    double getVolume();
}

// 圆类：保存底面半径，并提供计算底面积的方法。
class CircleBase {
    protected final double radius;

    public CircleBase(double radius) {
        this.radius = radius;
    }

    public double getBaseArea() {
        return Math.PI * radius * radius;
    }
}

// 圆柱体继承圆类，并实现体积接口。
class CylinderSolid extends CircleBase implements Volume {
    private final double height;

    public CylinderSolid(double radius, double height) {
        super(radius);
        this.height = height;
    }

    // 两个底面的面积加上侧面积。
    public double getSurfaceArea() {
        return 2 * getBaseArea() + 2 * Math.PI * radius * height;
    }

    @Override
    public double getVolume() {
        return getBaseArea() * height;
    }
}

// 圆锥体继承圆类，并实现体积接口。
class ConeSolid extends CircleBase implements Volume {
    private final double height;

    public ConeSolid(double radius, double height) {
        super(radius);
        this.height = height;
    }

    // 由半径和高求母线长度，再将底面积和侧面积相加。
    public double getSurfaceArea() {
        double slantHeight = Math.sqrt(radius * radius + height * height);
        return getBaseArea() + Math.PI * radius * slantHeight;
    }

    @Override
    public double getVolume() {
        return getBaseArea() * height / 3;
    }
}

public class SolidVolumeDemo {
    public static void main(String[] args) {
        CylinderSolid cylinder = new CylinderSolid(3, 4);
        ConeSolid cone = new ConeSolid(3, 4);
        System.out.printf("圆柱体表面积：%.2f%n", cylinder.getSurfaceArea());
        System.out.printf("圆柱体体积：%.2f%n", cylinder.getVolume());
        System.out.printf("圆锥体表面积：%.2f%n", cone.getSurfaceArea());
        System.out.printf("圆锥体体积：%.2f%n", cone.getVolume());
    }
}
