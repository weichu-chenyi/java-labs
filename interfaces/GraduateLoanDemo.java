// 学生接口：设置和获取每学期学费。
interface StudentTuition {
    void setTuition(int tuition);
    int getTuition();
}

// 教师接口：设置和获取月工资。
interface TeacherSalary {
    void setSalary(int salary);
    int getSalary();
}

class GraduateStudent implements StudentTuition, TeacherSalary {
    private final String name;
    private final String gender;
    private final int age;
    private int tuition; // 每学期学费，单位为元
    private int salary;  // 月工资，单位为元

    public GraduateStudent(String name, String gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    @Override
    public void setTuition(int tuition) {
        this.tuition = tuition;
    }

    @Override
    public int getTuition() {
        return tuition;
    }

    @Override
    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public int getSalary() {
        return salary;
    }

    public void showInfo() {
        System.out.printf("姓名：%s，性别：%s，年龄：%d%n", name, gender, age);
    }
}

public class GraduateLoanDemo {
    public static void main(String[] args) {
        GraduateStudent student = new GraduateStudent("李明", "男", 24);
        student.setTuition(5500);
        student.setSalary(1000);

        // 按一年 12 个月、两个学期计算。
        int annualIncome = student.getSalary() * 12;
        int annualTuition = student.getTuition() * 2;
        int balance = annualIncome - annualTuition;

        student.showInfo();
        System.out.println("年收入：" + annualIncome + " 元");
        System.out.println("年学费：" + annualTuition + " 元");
        System.out.println("收入减去学费：" + balance + " 元");
        if (balance < 2000) {
            System.out.println("需要贷款");
        }
    }
}
