import java.util.Scanner;
//多组   二维数组
public class Main09 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
       //这个位置也写错了 long sum = 0;
//       写错位置了  组数行数不应该在这写
        for(int k = 0; k < t; k++){
            int n = in.nextInt();
            int m = in.nextInt();
            long sum = 0;
            for(int i = 0; i < n; i++){
                for(int j = 0; j < m; j++){
                    sum += in.nextInt();
                }
            }
            System.out.println(sum);
        }
    }
}
