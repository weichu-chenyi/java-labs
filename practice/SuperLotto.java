import java.util.Random;
import java.util.Scanner;

public class SuperLotto {
    public static void main(String[] args) {
        //前区5个数字，不可重复，从1~35中选择，后区2个数字，不可重复，从1~12中选择
        //1.随机生成彩票号码
        int[] arrRandom = randomLotto();
        //2.用户输入彩票号码
        int[] arrUser = userLotto();
        //3.判断是否中奖(相同的号码前后区分别有几个，同区内不区分顺序)
        System.out.print("随机号码为：");
        sc(arrRandom);
        int frontCount = count(arrRandom, arrUser, 0, 5);
        int backCount = count(arrRandom, arrUser, 5, 7);
        System.out.println("前区中奖个数：" + frontCount);
        System.out.println("后区中奖个数：" + backCount);
        //4.判断几等奖
        /*
        一等奖5+2
        二等奖5+1
        三等奖5+0/4+2
        四等奖4+1/3+2
        五等奖4+0/3+1/2+2
        六等奖3+0/1+2/2+1/0+2
        */
        prize(frontCount, backCount);


    }

    //用户输入彩票号码
    public static int[] userLotto() {
        int[] arr = new int[7];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; ) {
            System.out.println("请输入第" + (i + 1) + "个彩票号码");
            if (!sc.hasNextInt()) {
                if (!sc.hasNext()) throw new IllegalArgumentException("输入不足，需要 7 个有效号码");
                sc.next();
                System.out.println("请输入整数");
                continue;
            }
            int num = sc.nextInt();
            //判断彩票号码是否合法(是否重复)
            if (num >= 1 && num <= 35 && same(arr, num, 0, i)) {
                arr[i] = num;
                i++;
            } else {
                System.out.println("您输入的彩票号码不合法，请重新输入");
            }
        }
        for (int i = 0; i < 2; ) {
            System.out.println("请输入第" + (i + 6) + "个彩票号码");
            if (!sc.hasNextInt()) {
                if (!sc.hasNext()) throw new IllegalArgumentException("输入不足，需要 7 个有效号码");
                sc.next();
                System.out.println("请输入整数");
                continue;
            }
            int num = sc.nextInt();
            //判断彩票号码是否合法(是否重复)
            if (num >= 1 && num <= 12 && same(arr, num, 5, 5 + i)) {
                arr[i + 5] = num;
                i++;
            } else {
                System.out.println("您输入的彩票号码不合法，请重新输入");
            }
        }
        //用户最终的彩票号码
        System.out.print("您输入的彩票号码为：");
        sc(arr);
        return arr;
    }

    //随机生成彩票号码
    public static int[] randomLotto() {
        int[] arr = new int[7];
        Random r = new Random();
        for (int i = 0; i < 5; ) {
            int num = r.nextInt(35) + 1;
            if (same(arr, num, 0, i)) {
                arr[i] = num;
                i++;
            }
        }
        for (int i = 0; i < 2; ) {
            int num = r.nextInt(12) + 1;
            if (same(arr, num, 5, 7)) {
                arr[i + 5] = num;
                i++;
            }
        }

        return arr;
    }

    //判断num是否在数组arr中
    public static boolean same(int[] arr, int num, int start, int end) {
        boolean flag = true;
        for (int i = start; i < end; i++) {
            if (num == arr[i]) {
                flag = false;
                break;
            }
        }
        return flag;
    }

    //彩票号码输出
    public static void sc(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < 6; i++) {
            System.out.print(arr[i] + ",");
        }
        System.out.print(arr[6]);
        System.out.println("]");
    }

    //统计相同个数
    public static int count(int[] arrRandom, int[] arrUser, int start, int end) {
        int count = 0;
        for (int i = start; i < end; i++) {
            for (int j = start; j < end; j++) {
                if (arrRandom[j] == arrUser[i]) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    //判断几等奖
    public static void prize(int frontCount, int backCount) {
        if (frontCount == 5 && backCount == 2)
            System.out.println("恭喜，中奖了一等奖");
        else if (frontCount == 5 && backCount == 1)
            System.out.println("恭喜，中奖了二等奖");
        else if (frontCount == 5 && backCount == 0 || frontCount == 4 && backCount == 2)
            System.out.println("恭喜，中奖了三等奖");
        else if (frontCount == 4 && backCount == 1 || frontCount == 3 && backCount == 2)
            System.out.println("恭喜，中奖了四等奖");
        else if (frontCount == 4 && backCount == 0 || frontCount == 3 && backCount == 1 || frontCount == 2 && backCount == 2)
            System.out.println("恭喜，中奖了五等奖");
        else if (frontCount == 3 && backCount == 0 || frontCount == 1 && backCount == 2 || frontCount == 2 && backCount == 1 || frontCount == 0 && backCount == 2)
            System.out.println("恭喜，中奖了六等奖");
        else
            System.out.println("未中奖");
    }
}
