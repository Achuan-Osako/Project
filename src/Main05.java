import java.util.Scanner;

import static java.lang.System.in;

public class Main05 {
    //多组  a+b
    public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     while(in.hasNextInt()){//while处理多个case,hasNextInt()判断是否有下一个整数
         int a = in.nextInt();
         int b = in.nextInt();
         if(a == 0 && b == 0){
             break;
         }
         System.out.println(a+b);
     }
    }
}
