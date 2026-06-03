package vonglap;
import java.util.Scanner;
//thực hiện hiển thị ra tổng các số lẻ từ 0 tới n.
public class intu0toin {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int tong = 0;
        for (int i = 0 ; i <= n;i++){
            if (i%2!=0){
                tong+=i;
            }
        }
        System.out.print(tong);
    }
}
