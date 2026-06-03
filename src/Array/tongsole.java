package Array;
import java.util.Scanner;
public class tongsole {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0 ; i < n ; i++){
            a[i] = sc.nextInt();
        }
        int tong =0;
        for(int i = 0 ; i <n ; i++){
            if (a[i]%2!=0 && a[i]>0){
                tong+=a[i];
            }
        }
        System.out.print(tong);
        sc.close();
    }
}
