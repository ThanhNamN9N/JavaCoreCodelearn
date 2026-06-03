package kituvachuoikitu;
import java.util.Scanner;
public class inkitu {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String c = sc.next();
        int k = sc.nextInt();
        System.out.print(c.charAt(k-1));
    }

}
