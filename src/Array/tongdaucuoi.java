package Array;
import java.util.Scanner;
public class tongdaucuoi {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a =  new int[n];
        for (int i = 0 ; i < a.length; i++){
            a[i] = sc.nextInt();
        }
        System.out.print(a[0] + a[n-1]);
    }
}
