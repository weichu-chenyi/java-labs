// 学校类：保存录取分数线，提供设置和获取方法。
class School {
    private int entryScore; // 录取分数线

    public void setEntryScore(int entryScore) {
        this.entryScore = entryScore;
    }

    public int getEntryScore() {
        return entryScore;
    }
}

// 学生类：保存学生信息，提供两项成绩的获取方法。
class Student {
    String name;          // 姓名
    String studentNumber; // 学号
    private int overallScore; // 综合成绩
    private int athleticScore; // 体育成绩

    // 创建学生对象时设置姓名、学号及成绩。
    public Student(String name, String studentNumber,
                   int overallScore, int athleticScore) {
        this.name = name;
        this.studentNumber = studentNumber;
        this.overallScore = overallScore;
        this.athleticScore = athleticScore;
    }

    public int getOverallScore() {
        return overallScore;
    }

    public int getAthleticScore() {
        return athleticScore;
    }
}

// 录取类：根据学校分数线和学生成绩判断是否录取。
class Admission {
    public boolean isAdmitted(School school, Student student) {
        return student.getOverallScore() > school.getEntryScore()
                || (student.getAthleticScore() >= 90
                    && student.getOverallScore() > 300);
    }

    // 对符合条件的学生输出信息和“被录取”。
    public void showResult(School school, Student student) {
        if (isAdmitted(school, student)) {
            System.out.println("姓名：" + student.name
                    + "，学号：" + student.studentNumber);
            System.out.println("综合成绩：" + student.getOverallScore()
                    + "，体育成绩：" + student.getAthleticScore());
            System.out.println("被录取");
        }
    }
}

// 主类：创建学校、录取对象和若干学生对象。
public class AdmissionDemo {
    public static void main(String[] args) {
        School school = new School();
        school.setEntryScore(500);
        Admission admission = new Admission();
        Student student1 = new Student("张三", "2026001", 520, 80);
        Student student2 = new Student("李四", "2026002", 320, 95);
        Student student3 = new Student("王五", "2026003", 280, 95);
        admission.showResult(school, student1);
        admission.showResult(school, student2);
        admission.showResult(school, student3);
    }
}
