package Caccaudieukien;
import java.util.Scanner;
//Viết chương trình nhập từ bàn phím 3 số nguyên a, b, c.
//Sau đó hãy kiểm tra xem a, b, c có tạo thành một dãy số tăng dần hoặc giảm dần hay không.
public class kiemtratanggiamdan {
    public static void main(String[] args) {
        Scanner se = new Scanner(System.in);
        int c = se.nextInt();
        int d = se.nextInt();
        int e = se.nextInt();
        if(c>=d&&d>=e){
            System.out.println("decreasing");
        }
        else if(c<=d&&d<=e){
            System.out.println("increasing");
        }
        else{
            System.out.println("neither increasing nor decreasing order");
        }
        se.close();
    }
}