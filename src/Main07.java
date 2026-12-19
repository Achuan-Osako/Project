import java.util.Scanner;
//多组  一维数组
public class Main07 {
    //    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        while (in.hasNextInt()){
//            int n = in.nextInt();//组的长度
//            long sum = 0;
//            for (int k = 0; k < n; k++) {
//                sum += in.nextInt();
//            }
//            System.out.println(sum);
//        }
//    }做错了
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();//询问组数
        for (int k = 0; k < t; k++) {
            int n = in.nextInt();//询问组的长度
            long sum = 0;
            for (int i = 0; i < n; i++) {//定义一个不同与k的变量i
                sum += in.nextInt();
            }
            System.out.println(sum);
        }
    }
}

