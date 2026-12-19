import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("请输入一行字符串：");
            // 读取整行，字符串中间的空格也会保留。
            String input = scanner.nextLine();
            System.out.println("字符串长度：" + input.length());

            // 将字符串放入 StringBuilder，再调用 reverse 方法反转。
            String reversed = new StringBuilder(input).reverse().toString();
            System.out.println("反转结果：" + reversed);
        }
    }
}
