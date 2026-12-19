import java.io.*;

public class MergeFiles {
    public static void main(String[] args) throws IOException {
        // 先打开两个输入文件，再依次把原始字节写入同一个输出流。
        try (InputStream first = new FileInputStream("first.txt");
             InputStream second = new FileInputStream("second.txt");
             OutputStream out = new FileOutputStream("merged.txt")) {
            first.transferTo(out);
            second.transferTo(out);
        }
        System.out.println("两个文件已合并到 merged.txt。");
    }
}
