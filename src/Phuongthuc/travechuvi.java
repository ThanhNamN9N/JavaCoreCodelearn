package Phuongthuc;
import java.util.Scanner;
public class travechuvi {
    public static double chuvi(double r){
        return 2*r*3.14;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        System.out.print(chuvi(r));
        sc.close();
    }
}
