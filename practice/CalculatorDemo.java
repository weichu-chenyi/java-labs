import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

// 计算器接口：约定加、减、乘、除四种运算。
interface Calculator {
    double add(double left, double right);
    double subtract(double left, double right);
    double multiply(double left, double right);
    double divide(double left, double right);
}

class BasicCalculator implements Calculator {
    @Override
    public double add(double left, double right) {
        return left + right;
    }

    @Override
    public double subtract(double left, double right) {
        return left - right;
    }

    @Override
    public double multiply(double left, double right) {
        return left * right;
    }

    @Override
    public double divide(double left, double right) {
        // 除数为零时给出明确的错误信息。
        if (right == 0) {
            throw new ArithmeticException("除数不能为 0。");
        }
        return left / right;
    }
}

public class CalculatorDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("请输入算式，各项用空格分隔，例如 12 / 5：");
        String line = reader.readLine();
        if (line == null) {
            return;
        }

        String[] parts = line.strip().split("\\s+");
        if (parts.length != 3) {
            System.out.println("请输入两个数和一个运算符。");
            return;
        }

        Calculator calculator = new BasicCalculator();
        try {
            double left = Double.parseDouble(parts[0]);
            double right = Double.parseDouble(parts[2]);
            // 根据运算符，通过接口调用相应的方法。
            double result = switch (parts[1]) {
                case "+" -> calculator.add(left, right);
                case "-" -> calculator.subtract(left, right);
                case "*", "x" -> calculator.multiply(left, right);
                case "/" -> calculator.divide(left, right);
                default -> throw new IllegalArgumentException("不支持该运算符。");
            };
            System.out.printf(Locale.ROOT, "运算结果：%.2f%n", result);
        } catch (NumberFormatException e) {
            System.out.println("请输入有效的数字。");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
