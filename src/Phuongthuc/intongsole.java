package Phuongthuc;
import java.util.Scanner;
public class intongsole {
    public static int tongsole(int n){
        if (n==1){
            return 1;
        }
        if (n%2==0){
            return tongsole(n-1);
        }
        else {
            return n+ tongsole(n-1);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(tongsole(n));
        sc.close();
    }
}
