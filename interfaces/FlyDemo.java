// 飞行接口：约定会飞的对象都要实现 fly 方法。
interface Flyable {
    void fly();
}

class Bird implements Flyable {
    @Override
    public void fly() {
        System.out.println("鸟扇动翅膀飞行。");
    }
}

class Airplane implements Flyable {
    @Override
    public void fly() {
        System.out.println("飞机依靠发动机提供的推力飞行。");
    }
}

// 在主方法中创建两个对象，通过同一接口调用各自的实现。
public class FlyDemo {
    public static void main(String[] args) {
        Flyable airplane = new Airplane();
        Flyable bird = new Bird();
        airplane.fly();
        bird.fly();
    }
}
