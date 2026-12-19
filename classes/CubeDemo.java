// 立方体类：用边长计算表面积和体积。
class Cube {
    private double length; // 立方体的边长

    // 设置边长。
    public void setLength(double length) {
        this.length = length;
    }

    // 获取边长。
    public double getLength() {
        return length;
    }

    // 表面积等于 6 乘以边长的平方。
    public double getSurfaceArea() {
        return 6 * length * length;
    }

    // 体积等于边长的立方。
    public double getVolume() {
        return length * length * length;
    }
}

// 主类：创建立方体对象，设置边长并输出计算结果。
public class CubeDemo {
    public static void main(String[] args) {
        Cube cube = new Cube();
        cube.setLength(5);
        System.out.println("边长：" + cube.getLength());
        System.out.println("表面积：" + cube.getSurfaceArea());
        System.out.println("体积：" + cube.getVolume());
    }
}
