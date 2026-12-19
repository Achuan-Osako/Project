import java.util.Scanner;
//单组    二维数组
//知一反三：   static long sum = 0;   // 这才算「全局」级别的，写在类里、main 外面；	类里所有方法都能用
//long sum = 0;      // 变量：sum = 0 之后还能 sum += 5，随便改
//final long MAX = 100;  // 常量：定义后再赋值编译直接报错
public class Main08 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        long sum = 0;//局部变量（sum 在 main 里），main 执行完就销毁
        for(int k = 0; k < n; k++) {
            for (int i = 0; i < m; i++) {
                //在这定义sum = 0是错的 long sum = 0;
                sum += in.nextInt();//注意二维数组里面in.nextInt()的使用
            }
        }
        System.out.println(sum);//赋值后就变了
    }
}
