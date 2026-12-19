import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

public class AverageDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("请输入一行数字，用空格分隔：");
        String line = reader.readLine();
        if (line == null || line.isBlank()) {
            System.out.println("请至少输入一个数。");
            return;
        }

        // 去掉行首和行尾的空白，再按连续空白拆分数字。
        String[] numbers = line.strip().split("\\s+");
        double sum = 0;
        try {
            for (String number : numbers) {
                sum += Double.parseDouble(number);
            }
        } catch (NumberFormatException e) {
            System.out.println("输入有误，请输入有效的数字。");
            return;
        }

        double average = sum / numbers.length;
        System.out.printf(Locale.ROOT, "平均数：%.2f%n", average);
    }
}
