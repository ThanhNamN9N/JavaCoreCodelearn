package Phuongthuc;
import java.util.Scanner;
public class tongcuamang {
    public static int tongmang(int[] arr , int n){
        if(n==1) return arr[0];
        return arr[n-1] + tongmang(arr , n-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0 ; i < a.length; i++){
            a[i] = sc.nextInt();
        }
        System.out.print(tongmang(a,n));
        sc.close();
    }
}
