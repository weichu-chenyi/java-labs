import java.util.Scanner;

// 只在题目指定的两种除法中抛出此异常。
class SpecialDivisionException extends Exception {
    public SpecialDivisionException() {
        super("不能计算 100 ÷ 13 或 100 ÷ 4。");
    }
}

public class DivisionDemo {
    static double divide(double a, double b) throws SpecialDivisionException {
        if (a == 100 && (b == 13 || b == 4)) {
            throw new SpecialDivisionException();
        }
        // 浮点数除以零不会自动抛出算术异常。
        if (b == 0) {
            throw new ArithmeticException("除数不能为零。");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("请输入被除数和除数：");
        double a = in.nextDouble();
        double b = in.nextDouble();
        try {
            System.out.println("商为 " + divide(a, b));
        } catch (SpecialDivisionException | ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
