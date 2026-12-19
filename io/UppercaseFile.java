import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class UppercaseFile {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("text.txt");
        // 先完整读取 UTF-8 文本，再将转换结果写回同一路径。
        String text = Files.readString(file);
        String upper = text.toUpperCase(Locale.ROOT);
        Files.writeString(file, upper);
        System.out.println("已将大写结果写回 text.txt。");
    }
}
