package whilevadowhile;
import java.util.Scanner;
//hiển thị ra màn hình các số từ a tới b mà chia hết cho cả 3 và 5.
public class hienthisochiahet3va5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        while (a<=b) {
         if (a%3==0 && a%5==0){
             System.out.print(a+" ");
         }
         a++;
        }
    }
}
