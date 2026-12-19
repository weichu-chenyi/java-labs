import java.util.Scanner;

public class CharArrayDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char[] letters = new char[5];
        System.out.println("请在一行中输入 5 个字符：");
        String line = in.nextLine();
        if (line.length() < letters.length) {
            System.out.println("输入不足 5 个字符。");
            return;
        }

        // 依次写入数组。若有第六个字符，捕获越界异常。
        try {
            for (int i = 0; i < line.length(); i++) {
                letters[i] = line.charAt(i);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组越界，只保留前 5 个字符。");
        }
        System.out.println("数组内容：" + new String(letters));
    }
}
