import java.io.*;
import java.nio.file.*;

public class StudentScores {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("scores.txt");
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("每行输入姓名、学号、成绩，用空格分隔，空行结束。");

        // 每个学生占一行。写完关闭输出流，再从文件中读取成绩。
        try (BufferedWriter out = Files.newBufferedWriter(file)) {
            String line;
            while ((line = in.readLine()) != null && !line.isBlank()) {
                String[] fields = line.strip().split("\\s+");
                if (fields.length != 3) {
                    System.out.println("请按格式重新输入这一行。");
                    continue;
                }
                try {
                    double score = Double.parseDouble(fields[2]);
                    out.write(fields[0] + " " + fields[1] + " " + score);
                    out.newLine();
                } catch (NumberFormatException e) {
                    System.out.println("成绩应为数字，请重新输入这一行。");
                }
            }
        }

        int count = 0;
        double sum = 0, max = 0, min = 0;
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                double score = Double.parseDouble(line.split(" ")[2]);
                // 将第一条记录作为最大值和最小值的初值。
                if (count == 0 || score > max) max = score;
                if (count == 0 || score < min) min = score;
                sum += score;
                count++;
            }
        }
        if (count == 0) {
            System.out.println("没有成绩记录。");
            return;
        }
        System.out.printf("平均分 %.2f，最高分 %.2f，最低分 %.2f%n",
                sum / count, max, min);
    }
}
