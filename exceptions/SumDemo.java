// 分别表示只输入一个参数和没有输入参数。
class OnlyOneException extends Exception {
    public OnlyOneException() {
        super("只输入了一个数，还需要一个数。");
    }
}

class NoOprandException extends Exception {
    public NoOprandException() {
        super("没有输入参数，请输入两个数。");
    }
}

public class SumDemo {
    // 在访问数组元素前检查命令行参数个数。
    static double sum(String[] args)
            throws OnlyOneException, NoOprandException {
        if (args.length == 0) {
            throw new NoOprandException();
        }
        if (args.length == 1) {
            throw new OnlyOneException();
        }
        return Double.parseDouble(args[0]) + Double.parseDouble(args[1]);
    }

    public static void main(String[] args) {
        try {
            System.out.println("两数之和为 " + sum(args));
        } catch (OnlyOneException | NoOprandException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("参数必须是数字。");
        }
    }
}
