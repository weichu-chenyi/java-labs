public class UppercaseLetters {
    public static void main(String[] args) {
        // 先检查命令行参数，避免访问空字符串的首字符。
        if (args.length == 0 || args[0].isEmpty()) {
            System.out.println("请提供一个非空的字符串参数。");
            return;
        }

        String input = args[0];
        System.out.println(input);
        if (!Character.isUpperCase(input.charAt(0))) {
            System.out.println("第一个字母不是大写字母！");
            return;
        }

        // 按原顺序保留所有大写字母，结果的长度就是大写字母个数。
        StringBuilder uppercase = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char letter = input.charAt(i);
            if (Character.isUpperCase(letter)) {
                uppercase.append(letter);
            }
        }
        System.out.println("大写字母个数：" + uppercase.length());
        System.out.println("提取结果：" + uppercase);
    }
}
