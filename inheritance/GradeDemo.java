// 学生类：保存姓名、学号和三门课成绩，提供平均分和信息显示方法。
class Student {
    private String name;          // 姓名
    private String studentNumber; // 学号
    private double score1, score2, score3; // 三门课成绩

    public Student(String name, String studentNumber,
                   double score1, double score2, double score3) {
        this.name = name;
        this.studentNumber = studentNumber;
        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;
    }

    // 计算三门课的平均成绩。
    public double getAverage() {
        return (score1 + score2 + score3) / 3.0;
    }

    // 显示所有学生共有的信息。
    public void showInfo() {
        System.out.println("姓名：" + name + "，学号：" + studentNumber);
        System.out.println("三门课成绩：" + score1 + "、" + score2 + "、" + score3);
        System.out.printf("平均成绩：%.2f%n", getAverage());
    }
}

// 本科生类：继承学生信息，平均成绩超过 60 分才能获得学位。
class Undergraduate extends Student {
    public Undergraduate(String name, String studentNumber,
                         double score1, double score2, double score3) {
        super(name, studentNumber, score1, score2, score3);
    }

    public boolean canGetDegree() {
        return getAverage() > 60;
    }
}

// 研究生类：继承学生信息，平均成绩超过 80 分才能获得学位。
class Graduate extends Student {
    public Graduate(String name, String studentNumber,
                    double score1, double score2, double score3) {
        super(name, studentNumber, score1, score2, score3);
    }

    public boolean canGetDegree() {
        return getAverage() > 80;
    }
}

// 主类：分别创建本科生和研究生对象，输出信息和学位判断结果。
public class GradeDemo {
    public static void main(String[] args) {
        Undergraduate undergraduate =
                new Undergraduate("张三", "2026001", 60, 70, 80);
        undergraduate.showInfo();
        System.out.println("本科生" +
                (undergraduate.canGetDegree() ? "能获得学位" : "不能获得学位"));
        Graduate graduate = new Graduate("李四", "2026002", 75, 80, 85);
        graduate.showInfo();
        System.out.println("研究生" +
                (graduate.canGetDegree() ? "能获得学位" : "不能获得学位"));
    }
}
