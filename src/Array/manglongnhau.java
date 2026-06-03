package Array;
//sap xep tang dan
import java.util.Scanner;
public class manglongnhau {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0 ; i <n;i++){
            a[i] = sc.nextInt();
        }
        for (int i =0 ; i < n ;i++){
            for (int j = i+1; j <n;j++){
                if (a[i] > a[j]){
                    int denpin = a[j];
                    a[j] = a[i];
                    a[i] = denpin;
                }
            }
        }
        for(int i = 0 ; i < n;i++){
            System.out.print(a[i] + " ");
        }
        sc.close();
    }

}
