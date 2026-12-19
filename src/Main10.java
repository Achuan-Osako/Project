import java.util.Scanner;

public class Main10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        /**
         * next()：读「一个单词」——自动跳过空格和换行，读到下一块非空白内容为止。   读到空格就按读完处理，所以不能加空格
         * nextLine()：读「一整行」——从当前位置读到换行符为止，包括空格，读完后光标移到下一行
         */
        int n = in.nextInt();//读入字符串的长度
        String s = in.next();//读入字符串
//         *String 对象一旦创建，里面的字符就不能改了，它身上也没有 reverse()
//         *StringBuilder 是专为「修改字符串内容」设计的类，它身上自带现成的 reverse()
        System.out.println(new StringBuilder(s).reverse());
    }
}
