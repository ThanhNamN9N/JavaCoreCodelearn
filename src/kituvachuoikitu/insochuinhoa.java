package kituvachuoikitu;
import java.util.Scanner;
public class insochuinhoa{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int dem =0;
        for (int i = 0 ; i < s.length(); i++){
            if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'){
                dem++;
            }
        }
        System.out.print(dem);
        sc.close();
    }
}

