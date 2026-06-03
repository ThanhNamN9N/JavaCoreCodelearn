package whilevadowhile;
import java.util.Scanner;
//Sau đó hiển thị ra màn hình kết quả của a mu b
public class luythuaamub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int ketqua =1;
        while (b > 0) {

             ketqua *=a;
             b--;

        }
        System.out.print(ketqua);
    }
}
