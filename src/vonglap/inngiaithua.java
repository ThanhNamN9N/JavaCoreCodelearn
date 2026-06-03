package vonglap;
import java.util.Scanner;
public class inngiaithua {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int tich = 1;
        for(int i =1 ; i <=n ; i++){
            tich *= i;
        }
        System.out.print(tich);
    }

}
