package Caccaudieukien;
import java.util.Scanner;
//Viết chương trình nhập từ bàn phím số nguyên a.
//Bạn hãy kiểm tra xem a có nằm trong đoạn [10, 100] không,
//nếu có thì hiển thị ra màn hình:
public class Kiemtragiatritrong1chuoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a>=10&&a<=100){
            System.out.print(a +"{P} is in the range [10, 100]");
        }
        else {
            System.out.print( a+ "{P} is not in the range [10, 100]");
        }
        sc.close();
    }
}