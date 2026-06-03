package kituvachuoikitu;
import java.util.Scanner;
public class solanlap {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char c = sc.next().charAt(0);
        int tong =0;
        for (int i = 0 ; i < s.length(); i++){
            if (c == s.charAt(i)){
                  tong++;
            }
        }
        System.out.print(tong);
        sc.close();
    }
}
