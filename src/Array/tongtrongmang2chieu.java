package Array;
import java.util.Scanner;
public class tongtrongmang2chieu {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] p = new int[n][m];
        for(int i = 0 ; i <n;i++){
            for (int j = 0 ; j <m;j++){
                p[i][j] = sc.nextInt();
            }
        }
        int tong =0;
        for(int i = 0 ; i <n; i++){
            for(int j = 0 ; j < m;j++){
                if(p[i][j] %5==0){
                    tong += p[i][j];
                }
            }
        }
        System.out.print(tong);
        sc.close();
    }
}
