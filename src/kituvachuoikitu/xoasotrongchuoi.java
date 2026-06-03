package kituvachuoikitu;
import java.util.Scanner;
public class xoasotrongchuoi {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        for (char c = '0'; c <='9'; c++){
          String chuoi = String.valueOf(c);
          s =s.replace(chuoi, "");
        }
        System.out.print(s);
    }
}
