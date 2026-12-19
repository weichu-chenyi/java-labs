import java.util.Arrays;
import java.util.Random;

public class RandomArray {
    public static void main(String[] args) {
        int k = 12;
        int[] numbers = generateArray(k);
        printArray(numbers);
    }

    // 生成包含 k 个随机整数的数组，50 和 100 均可取到。
    public static int[] generateArray(int k) {
        Random random = new Random();
        int[] numbers = new int[k];
        for (int i = 0; i < k; i++) {
            numbers[i] = random.nextInt(51) + 50;
        }
        return numbers;
    }

    // 输出数组中的所有元素。
    public static void printArray(int[] numbers) {
        System.out.println(Arrays.toString(numbers));
    }
}
