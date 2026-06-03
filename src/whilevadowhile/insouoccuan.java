package whilevadowhile;
import java.util.Scanner;
//hiển thị ra màn hình số các ước số của n
public class insouoccuan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;
        while (i <= n) {
          if (n%i==0){
              System.out.print(i+" ");
          }
          i++;
        }
    }
}