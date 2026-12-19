import java.util.Scanner;

import static java.lang.System.in;

public class Main06 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        long sum = 0;
        for(int k = 0; k < n; k++){
            sum += in.nextInt();
        }
        System.out.println(sum);
    }
}

